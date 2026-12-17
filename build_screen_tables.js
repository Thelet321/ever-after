const fs = require("fs");

// Each screen: insertion location (right after its image paragraph), and table rows.
// Column order: col0 = תאור הקובץ (left, read last in RTL), col1 = שם קובץ (right, read first)
const screens = [
  {
    loc: 4586, // 4.10 - highest index, processed first
    rows: [
      ["תאור הקובץ", "שם קובץ"],
      ["מנהל את רעיונות העיצוב לפי קטגוריה", "DesignIdeaController.java"],
      ["לוח ה-moodboard להצגת וארגון ההשראה העיצובית", "DesignBoardPage.jsx"],
    ],
  },
  {
    loc: 4491, // 4.9
    rows: [
      ["תאור הקובץ", "שם קובץ"],
      ["מנהל את פריטי הרכישה והתקציב", "ShoppingItemController.java"],
      ["מחשב ניצול תקציב ומפיק התרעת חריגה ותרשים פילוח", "BudgetService.java"],
      ["מסך רשימת הקניות והתקציב", "BudgetPage.jsx"],
    ],
  },
  {
    loc: 4405, // 4.8
    rows: [
      ["תאור הקובץ", "שם קובץ"],
      ["מנהל את מאגר הספקים", "VendorController.java"],
      ["מטפל בלוגיקת סטטוס ההתקשרות והמחיר מול כל ספק", "VendorService.java"],
      ["מסך ניהול הספקים", "VendorsPage.jsx"],
    ],
  },
  {
    loc: 4324, // 4.7
    rows: [
      ["תאור הקובץ", "שם קובץ"],
      ["מנהל את השירים שהוצעו ואת אישורם/דחייתם", "SongRequestController.java"],
      ["מרכז את לוגיקת אישור/דחייה ובניית רשימת ההשמעה הסופית", "SongRequestService.java"],
      ["מסך ניהול המוזיקה", "MusicManagementPage.jsx"],
    ],
  },
  {
    loc: 4234, // 4.6
    rows: [
      ["תאור הקובץ", "שם קובץ"],
      ["מנהל את השולחנות ואת קיבולתם", "TableController.java"],
      ["משבץ אורחים לשולחנות ובודק קיבולת והתנגשויות, בנעילה אופטימית מול עדכונים מקביליים", "SeatingAssignmentService.java"],
      ["מסך הגרירה-ושחרור (drag & drop) לשיבוץ אורחים", "SeatingBoardPage.jsx"],
    ],
  },
  {
    loc: 4150, // 4.5
    rows: [
      ["תאור הקובץ", "שם קובץ"],
      ["חושף endpoints לסינון, חיפוש ועדכון סטטוס אורחים ע\"י המנהל", "GuestController.java"],
      ["טבלת האורחים הניהולית עם סינון, חיפוש וכפתור וואטסאפ", "GuestsManagementPage.jsx"],
    ],
  },
  {
    loc: 4065, // 4.4
    rows: [
      ["תאור הקובץ", "שם קובץ"],
      ["מרכז נתוני סיכום (אישורי הגעה, תקציב, ספקים, שירים) עבור לוח הבקרה", "DashboardController.java"],
      ["רכיב React המציג את תצוגת-העל הניהולית", "DashboardPage.jsx"],
    ],
  },
  {
    loc: 3987, // 4.3
    rows: [
      ["תאור הקובץ", "שם קובץ"],
      ["מאמת התחברות מנהל מול Spring Security ומחזיר טוקן גישה", "AuthController.java"],
      ["מסך ההתחברות של הצד הניהולי", "AdminLoginPage.jsx"],
    ],
  },
  {
    loc: 3912, // 4.2
    rows: [
      ["תאור הקובץ", "שם קובץ"],
      ["מקבל אישור הגעה והצעת שיר מהאורח ושומר אותם במסד הנתונים", "GuestController.java"],
      ["מבצע ולידציה על הקלט (מספר מלווים, פרטי קשר) ומטפל בלוגיקת אישור ההגעה", "GuestService.java"],
      ["טופס React לאישור הגעה והצעת שיר", "GuestEntryForm.jsx"],
    ],
  },
  {
    loc: 3804, // 4.1 - lowest index, processed last
    rows: [
      ["תאור הקובץ", "שם קובץ"],
      ["חושף endpoint ציבורי (ללא התחברות) להצגת פרטי האירוע לפי קישור ההזמנה", "EventPublicController.java"],
      ["רכיב React המציג את עמוד הנחיתה, ספירה לאחור וכפתור מעבר לטופס אישור הגעה", "InvitationPage.jsx"],
    ],
  },
];

const C = 2;
const requests = [];

for (const s of screens) {
  const R = s.rows.length;
  const loc = s.loc;
  requests.push({ insertTable: { rows: R, columns: C, location: { index: loc } } });

  const afterTableIndex = loc + 3 + R * (2 * C + 1);
  requests.push({
    updateParagraphStyle: {
      range: { startIndex: afterTableIndex, endIndex: afterTableIndex + 1 },
      paragraphStyle: { namedStyleType: "NORMAL_TEXT" },
      fields: "namedStyleType",
    },
  });

  // cell fill, last-to-first within this table
  for (let r = R - 1; r >= 0; r--) {
    for (let c = C - 1; c >= 0; c--) {
      const idx = loc + 4 + 5 * r + 2 * c;
      requests.push({ insertText: { location: { index: idx }, text: s.rows[r][c] } });
    }
  }

}

fs.writeFileSync(
  require("path").join(__dirname, "screen_tables_requests.json"),
  JSON.stringify(requests)
);
console.log("total requests:", requests.length);
