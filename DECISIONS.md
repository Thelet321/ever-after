# תיעוד החלטות טכניות - The Ever After

מסמך זה מרכז החלטות עיצוב/מימוש שהתקבלו תוך כדי כתיבת שכבת ה-Entities (JPA/Hibernate), מעבר למה שכתוב באופן ישיר במסמך התכנון הראשוני.

## Lombok
שימוש באנוטציות פרטניות - `@Getter @Setter @NoArgsConstructor @AllArgsConstructor` - ולא ב-`@Data`.
**סיבה:** `@Data` מייצר אוטומטית גם `toString`/`equals`/`hashCode`, שעלולים להיכנס לרקורסיה אינסופית כש-Entities מצביעים זה על זה (למשל `WeddingEvent` → `User` → ... ).

## שדות כספיים - BigDecimal
שדות כסף (`budgetTotal`, `price`, `estimatedCost`, `actualCost`) מוגדרים כ-`BigDecimal`, לא `Integer`/`Double`.
**סיבה:** מניעת אובדן דיוק (Floating Point Precision) בחישובי כסף.

## תאריכים - LocalDate
שימוש ב-`java.time.LocalDate` ולא ב-`java.util.Date` הישן.

## שמות טבלאות (@Table)
שמות הטבלאות (`Users`, `WeddingEvent`, `Guests` וכו') נשארו עם אותיות גדולות, בדיוק כפי שנכתבו ב-ERD של מסמך התכנון המאושר - לשם עקביות מול המסמך שהוגש.
**הערה:** ב-Linux, MySQL רגיש לרישיות בשמות טבלאות (ב-Windows לא) - FYI בלבד, לא דורש שינוי כרגע.

## WeddingTable ולא Table
הטבלה "Tables" מומשה כמחלקת Java בשם `WeddingTable`, לא `Table`.
**סיבה:** `Table` הוא בדיוק שם האנוטציה `jakarta.persistence.Table` - מחלקה בשם זהה הייתה גורמת להתנגשות imports בקבצים אחרים שישתמשו גם באנוטציה וגם ברצו לייבא את המחלקה.

## SeatingAssignment - קשר ל-Guest הוא @ManyToOne (לא @OneToOne)
**החלטה:** הקשר `SeatingAssignment.guest` הוא `@ManyToOne`, כלומר אורח אחד (`Guest`) יכול להיות מקושר למספר שורות `SeatingAssignment`.
**סיבה:** זה פותר את נושא ה-`plus_ones` - כל מלווה של אורח מקבל שורת `SeatingAssignment` נפרדת משלו (מושב/`seat_number` נפרד), אבל כל השורות האלה מצביעות לאותו `guest_id` (האורח הרשמי שהזמין את המלווים). כך ניתן לשבץ כל מלווה למושב ספציפי משלו, בלי ליצור עבורו שורת `Guest` נפרדת.

## SeatingAssignment - מפתח ראשי (id) במקום Composite Key
במסמך התכנון, לטבלת `SeatingAssignments` לא מוגדר `id` נפרד - המפתח "הטבעי" הוא השילוב של `guest_id` + `table_id` (טבלת קשר קלאסית).
**החלטה בפועל:** נוסף `id` גולמי (`@GeneratedValue(IDENTITY)`), כמו בכל שאר ה-Entities, במקום לממש Composite Key (`@EmbeddedId`/`@IdClass`).
**סיבה:** פשטות - Composite Key הוא פיצ'ר JPA מתקדם יותר, וזה גם מאפשר (בעקבות ההחלטה הקודמת) יותר משורת שיבוץ אחת לאותו אורח (למלווים), מה שלא תואם להגדרת Primary Key ייחודי מבוסס guest_id+table_id בלבד.
