const fs = require("fs");
const path = require("path");
const {
  Document, Packer, Paragraph, TextRun, HeadingLevel, AlignmentType,
  ImageRun, Table, TableRow, TableCell, WidthType, BorderStyle,
  Numbering, LevelFormat, PageBreak, ShadingType, VerticalAlign
} = require("docx");

const BASE = __dirname;
const MOCK = path.join(BASE, "wedding-mockups");
const SHOT = path.join(MOCK, "screenshots");

const FONT = "Arial";

// ---------- helpers ----------

function heading(text, level) {
  return new Paragraph({
    heading: level,
    bidirectional: true,
    alignment: AlignmentType.RIGHT,
    children: [new TextRun({ text, font: FONT })],
  });
}

function body(text, opts = {}) {
  return new Paragraph({
    bidirectional: true,
    alignment: AlignmentType.RIGHT,
    spacing: { after: 160 },
    children: [new TextRun({ text, font: FONT, size: 22, bold: !!opts.bold, italics: !!opts.italics })],
  });
}

function bullet(text, level = 0) {
  return new Paragraph({
    bidirectional: true,
    alignment: AlignmentType.RIGHT,
    numbering: { reference: "main-bullets", level },
    spacing: { after: 100 },
    children: [new TextRun({ text, font: FONT, size: 22 })],
  });
}

function fieldLine(label, text) {
  return new Paragraph({
    bidirectional: true,
    alignment: AlignmentType.RIGHT,
    spacing: { after: 60 },
    children: [
      new TextRun({ text: text, font: FONT, size: 20 }),
      new TextRun({ text: "  " + label + "  ", font: FONT, size: 20, bold: true }),
    ],
  });
}

const IMG_DIMS = {
  "01_invitation.png": [375, 900],
  "02_guest_entry.png": [375, 960],
  "03_admin_login.png": [1300, 700],
  "04_dashboard.png": [1300, 820],
  "05_guests.png": [1300, 820],
  "06_seating.png": [1300, 820],
  "07_music.png": [1300, 820],
  "08_vendors.png": [1300, 820],
  "09_budget.png": [1300, 820],
  "10_design_board.png": [1300, 820],
  "erd.png": [1300, 700],
  "arch.png": [1200, 640],
};

function imageParagraph(filename, displayWidth, captionText) {
  const [w, h] = IMG_DIMS[filename];
  const displayHeight = Math.round(displayWidth * (h / w));
  const filePath = path.join(SHOT, filename);
  const data = fs.readFileSync(filePath);
  const children = [
    new Paragraph({
      alignment: AlignmentType.CENTER,
      spacing: { before: 120, after: 80 },
      children: [
        new ImageRun({
          type: "png",
          data,
          transformation: { width: displayWidth, height: displayHeight },
        }),
      ],
    }),
  ];
  if (captionText) {
    children.push(new Paragraph({
      bidirectional: true,
      alignment: AlignmentType.CENTER,
      spacing: { after: 220 },
      children: [new TextRun({ text: captionText, font: FONT, size: 18, italics: true })],
    }));
  }
  return children;
}

function dbTableSimple(rows) {
  const colWidths = [1700, 4500, 4000]; // name | desc | fields  (document is RTL so first col visually rightmost)

  function headerCell(text, w) {
    return new TableCell({
      width: { size: w, type: WidthType.DXA },
      shading: { type: ShadingType.CLEAR, fill: "A8676B" },
      verticalAlign: VerticalAlign.CENTER,
      margins: { top: 80, bottom: 80, left: 100, right: 100 },
      children: [new Paragraph({
        bidirectional: true, alignment: AlignmentType.CENTER,
        children: [new TextRun({ text, font: FONT, size: 20, bold: true, color: "FFFFFF" })],
      })],
    });
  }

  function cell(text, w, opts = {}) {
    return new TableCell({
      width: { size: w, type: WidthType.DXA },
      margins: { top: 60, bottom: 60, left: 100, right: 100 },
      shading: opts.shade ? { type: ShadingType.CLEAR, fill: "F3E9E3" } : undefined,
      children: [new Paragraph({
        bidirectional: true,
        alignment: opts.center ? AlignmentType.CENTER : AlignmentType.RIGHT,
        children: [new TextRun({ text, font: FONT, size: 18, bold: !!opts.bold })],
      })],
    });
  }

  const header = new TableRow({
    tableHeader: true,
    children: [
      headerCell("שם הטבלה", colWidths[0]),
      headerCell("תיאור", colWidths[1]),
      headerCell("שדות עיקריים", colWidths[2]),
    ],
  });

  const body = rows.map(r => new TableRow({
    children: [
      cell(r.name, colWidths[0], { center: true, bold: true, shade: true }),
      cell(r.desc, colWidths[1]),
      cell(r.fields, colWidths[2]),
    ],
  }));

  return new Table({
    width: { size: colWidths[0] + colWidths[1] + colWidths[2], type: WidthType.DXA },
    columnWidths: colWidths,
    rows: [header, ...body],
  });
}

// ---------- content ----------

const titlePage = [
  new Paragraph({ spacing: { before: 2200 }, children: [] }),
  new Paragraph({
    alignment: AlignmentType.CENTER, bidirectional: true,
    children: [new TextRun({ text: "מסמך תכנון ראשוני", font: FONT, size: 56, bold: true, color: "A8676B" })],
  }),
  new Paragraph({
    alignment: AlignmentType.CENTER, bidirectional: true, spacing: { before: 200, after: 400 },
    children: [new TextRun({ text: "WedSpace — מערכת לניהול חתונה", font: FONT, size: 30, bold: true })],
  }),
  new Paragraph({
    alignment: AlignmentType.CENTER, bidirectional: true, spacing: { before: 800 },
    children: [new TextRun({ text: "סדנה בתכנות מתקדם בשפת Java (20503) — סמסטר 2027א", font: FONT, size: 22 })],
  }),
  new Paragraph({
    alignment: AlignmentType.CENTER, bidirectional: true, spacing: { before: 600 },
    children: [new TextRun({ text: "מגישה: תכלת אורנשטיין", font: FONT, size: 22 })],
  }),
  new Paragraph({
    alignment: AlignmentType.CENTER, bidirectional: true, spacing: { before: 120 },
    children: [new TextRun({ text: "מנחה: ניסים ברעמי", font: FONT, size: 22 })],
  }),
  new Paragraph({
    alignment: AlignmentType.CENTER, bidirectional: true, spacing: { before: 120 },
    children: [new TextRun({ text: "דצמבר 2026", font: FONT, size: 20, color: "808080" })],
  }),
  new Paragraph({ children: [new PageBreak()] }),
];

const sec1 = [
  heading("1. תיאור פונקציונלי", HeadingLevel.HEADING_1),
  body("WedSpace הינה מערכת מבוססת-אתר לניהול חתונה, המיועדת לזוג המתחתן (כצד מנהל) ולאורחים המוזמנים לאירוע (כצד אורח). הרעיון למערכת נולד מתוך צורך אישי: בתהליך תכנון חתונה מתגלה שהמידע הרלוונטי — רשימת אורחים, סידורי הושבה, ספקים, תקציב, השראה עיצובית ורשימת השמעה — מפוזר בין כלים נפרדים (קובצי Excel, הודעות וואטסאפ, רשימות על נייר), ללא מקום מרכזי אחד שמאחד את כל התהליך. המערכת נותנת מענה לבעיה זו, ומיועדת הן לשימוש אישי והן לשימוש חברים/זוגות נוספים המתכננים חתונה."),
  body("המערכת כוללת שני סוגי משתמשים: מנהל (בני הזוג המארגנים את האירוע, לאחר התחברות) ואורח (ניגש דרך קישור אישי להזמנה, ללא צורך בהרשמה). הפונקציונליות המרכזית מחולקת לעשרה מודולים:"),
  bullet("עמוד הזמנה (Landing Page) — עמוד נחיתה פתוח לכל מי שמקבל את קישור ההזמנה, ובו פרטי האירוע (תאריך, מיקום, שעות), ספירה לאחור וכפתור מעבר לאישור הגעה."),
  bullet("כניסת אורחים — טופס המאפשר לכל אורח לאשר הגעה (כולל מספר מלווים), למלא פרטי קשר, ולהציע שיר לרשימת ההשמעה של הערב."),
  bullet("כניסת ניהול — מסך התחברות נפרד לבני הזוג/מנהלי האירוע, המוביל ללוח הבקרה הניהולי."),
  bullet("לוח בקרה (Dashboard) — תצוגת-על של התקדמות ההכנות: סטטוס אישורי הגעה, ניצול תקציב, ספקים שסגרו ושירים שהוצעו."),
  bullet("ניהול אורחים — טבלת אורחים עם סינון וחיפוש, הצגת צד (חתן/כלה), סטטוס הגעה ומספר מלווים, וכפתור לשליחת הודעת וואטסאפ מהירה (קישור wa.me מוכן מראש) לכל אורח."),
  bullet("סידורי הושבה — מסך אינטראקטיבי (גרירה ושחרור) לשיבוץ אורחים לשולחנות, עם בדיקת קיבולת ואזהרה על התנגשויות שיבוץ."),
  bullet("ניהול מוזיקה — ניהול השירים שהוצעו על-ידי האורחים לצד הוספה ידנית, אישור/דחייה של הצעות, ובניית רשימת ההשמעה הסופית."),
  bullet("ניהול ספקים — מאגר ספקים לפי קטגוריה (צלם, קייטרינג, די-ג'יי ועוד), עם סטטוס התקשרות, מחיר וכפתור וואטסאפ לפנייה מהירה."),
  bullet("רשימת קניות ותקציב — ניהול פריטי רכישה מול תקציב משוער/בפועל לפי קטגוריה, כולל התרעה על חריגה מהתקציב ותרשים פילוח."),
  bullet("לוח השראה — לוח עיצובים (moodboard) לארגון רעיונות השראה לפי קטגוריה (פרחים, עיצוב שולחן, חופה, הזמנות, עוגה, תאורה)."),
  body("תיאור מפורט ועיצוב חזותי של כל אחד מהמסכים מופיע בסעיף 4."),
];

const sec2 = [
  heading("2. טכנולוגיות", HeadingLevel.HEADING_1),
  heading("שרת (Server) — Java", HeadingLevel.HEADING_2),
  bullet("Spring Boot — Spring Web (REST Controllers)."),
  bullet("Spring Data JPA — שכבת גישה לנתונים (ORM)."),
  bullet("Spring Security — אימות והרשאות, הפרדה בין הרשאות מנהל לאורח."),
  bullet("Maven — ניהול תלויות ובנייה."),
  bullet("Embedded Tomcat — שרת יישומים מוטמע, מטפל בכל בקשה בת'רד נפרד."),
  heading("בסיס נתונים", HeadingLevel.HEADING_2),
  bullet("MySQL (יחסי), עם נעילה אופטימית (@Version) לטיפול בגישה מקבילית של משתמשים לפעולות קריטיות (שיבוץ מקום, אישור הגעה כפול)."),
  heading("לקוח (Client) — JavaScript", HeadingLevel.HEADING_2),
  bullet("React — אפליקציית SPA הפונה לשרת באמצעות קריאות REST (JSON)."),
  heading("בקרת גרסאות", HeadingLevel.HEADING_2),
  bullet("Git."),
  heading("אישור שימוש בטכנולוגיה שאינה Java", HeadingLevel.HEADING_2),
  body("בהתאם לדרישות הקורס המאפשרות שילוב טכנולוגיה שאינה Java בתיאום ואישור מול המנחה, מבוקש בזאת לממש את צד הלקוח ב-JavaScript (React), כאשר צד השרת (כל הלוגיקה העסקית והגישה לנתונים) מיושם במלואו ב-Java כ-RESTful Web Service. כך בנויים כיום רוב האתרים בתעשייה, וחשוב שהפרויקט ישקף ארכיטקטורת Client–Server נפוצה זו."),
];

const sec3 = [
  heading("3. ארכיטקטורה", HeadingLevel.HEADING_1),
  body("המערכת בנויה בארכיטקטורת Client-Server תלת-שכבתית, התואמת את עקרון הפרדת השכבות (תצוגה / לוגיקה עסקית / נתונים) הנדרש בקורס:"),
  bullet("שכבת תצוגה (View) — אפליקציית React הרצה בדפדפן האורח/המנהל, ואחראית אך ורק על תצוגה ואינטראקציה; אינה ניגשת ישירות לבסיס הנתונים."),
  bullet("שכבת לוגיקה עסקית (Controllers + Services) — שכבת Spring Boot בצד השרת: Controllers חושפים REST API ומעבירים את הבקשה לשכבת Services (למשל GuestService, SeatingService, VendorService, BudgetService, SongRequestService) שבה מרוכזת הלוגיקה העסקית ואימות הקלט."),
  bullet("שכבת נתונים (Repositories) — ממשקי Spring Data JPA (GuestRepository, VendorRepository, SeatingRepository ועוד) המבצעים את הגישה בפועל לבסיס הנתונים."),
  body("טיפול בגישה מקבילית של מספר משתמשים: השרת מטפל בכל בקשה בת'רד נפרד (Embedded Tomcat). בפעולות הרגישות לתחרות בין משתמשים — למשל שני אורחים המנסים לשבץ את עצמם לאותו מקום פנוי באותו הרגע, או אישור הגעה כפול — מיושמת נעילה אופטימית (@Version ב-JPA), כך שהבקשה השנייה מזוהה כמתנגשת ומקבלת שגיאה ברורה במקום לדרוס את הנתונים שנשמרו קודם."),
  body("טיפול בחריגות: שגיאות עסקיות (חריגה מקיבולת שולחן, התנגשות שיבוץ, חריגה מהתקציב, קלט לא תקין) מטופלות במרכזיות באמצעות @ControllerAdvice, ומוחזרות ללקוח כהודעת שגיאה ברורה ב-JSON, כך שהממשק (React) יכול להציג לאורח/למנהל הודעה מתאימה."),
  ...imageParagraph("arch.png", 560, "איור 1: תרשים כללי של המערכת"),
];

const screenList = [
  ["01_invitation.png", "עמוד הזמנה", "עמוד נחיתה פתוח לאורחים — פרטי האירוע, ספירה לאחור וכפתור מעבר לאישור הגעה.", 270],
  ["02_guest_entry.png", "כניסת אורחים — אישור הגעה והצעת שיר", "טופס אישור הגעה (כולל מלווים), פרטי קשר, והצעת שיר לרשימת ההשמעה.", 270],
  ["03_admin_login.png", "כניסת ניהול", "מסך התחברות למנהלי האירוע (בני הזוג), המוביל ללוח הבקרה.", 520],
  ["04_dashboard.png", "לוח בקרה", "תצוגת-על: אישורי הגעה, ניצול תקציב, ספקים שסגרו ושירים שהוצעו.", 520],
  ["05_guests.png", "ניהול אורחים", "טבלת אורחים עם סינון, סטטוס הגעה, מלווים וכפתור וואטסאפ לכל אורח.", 520],
  ["06_seating.png", "סידורי הושבה", "שיבוץ אורחים לשולחנות בגרירה ושחרור, עם בדיקת קיבולת והתנגשויות.", 520],
  ["07_music.png", "ניהול מוזיקה", "אישור/דחייה של שירים שהוצעו על-ידי אורחים, ובניית רשימת ההשמעה הסופית.", 520],
  ["08_vendors.png", "ניהול ספקים", "מאגר ספקים לפי קטגוריה, עם סטטוס התקשרות, מחיר וכפתור וואטסאפ.", 520],
  ["09_budget.png", "רשימת קניות ותקציב", "פריטי רכישה מול תקציב משוער/בפועל, התרעת חריגה ותרשים פילוח.", 520],
  ["10_design_board.png", "לוח השראה", "לוח עיצובים (moodboard) לפי קטגוריה: פרחים, שולחן, חופה, הזמנות, עוגה, תאורה.", 520],
];

const sec4 = [heading("4. תיאור המסכים", HeadingLevel.HEADING_1)];
screenList.forEach(([file, title, desc, w], i) => {
  sec4.push(heading(`4.${i + 1} ${title}`, HeadingLevel.HEADING_2));
  sec4.push(body(desc));
  sec4.push(...imageParagraph(file, w, null));
});

const dbRows = [
  { name: "Users", desc: "משתמשי מערכת (בני הזוג / מנהלים)", fields: "id (PK), name, email, password, role" },
  { name: "WeddingEvent", desc: "אירוע החתונה — הטבלה המרכזית שאליה מתחברות שאר הטבלאות", fields: "id (PK), date, venue, invitation_text, owner_user_id (FK), budget_total" },
  { name: "Guests", desc: "אורחי האירוע", fields: "id (PK), event_id (FK), first_name, last_name, phone, side, rsvp_status, plus_ones" },
  { name: "SongRequests", desc: "שירים שהוצעו לאירוע", fields: "id (PK), event_id (FK), guest_id (FK), title, artist, status" },
  { name: "Tables", desc: "שולחנות באולם", fields: "id (PK), event_id (FK), name, capacity" },
  { name: "SeatingAssignments", desc: "טבלת קשר בין אורחים לשולחנות (שיבוץ בפועל)", fields: "guest_id (FK), table_id (FK), seat_number" },
  { name: "Vendors", desc: "ספקים", fields: "id (PK), event_id (FK), category, name, phone, status, price" },
  { name: "ShoppingItems", desc: "פריטי רכישה ותקציב", fields: "id (PK), event_id (FK), category, name, estimated_cost, actual_cost, purchased" },
  { name: "DesignIdeas", desc: "רעיונות עיצוב והשראה", fields: "id (PK), event_id (FK), category, title, notes" },
];

const sec5 = [
  heading("5. תיאור בסיס הנתונים", HeadingLevel.HEADING_1),
  body("בסיס הנתונים כולל תשע טבלאות. כל הטבלאות (למעט Users) מקושרות ל-WeddingEvent באמצעות event_id, כך שהמערכת תומכת עקרונית במספר אירועים (למשתמש מנהל יכול להיות יותר מאירוע אחד). הטבלה SeatingAssignments משמשת טבלת קשר בין Guests ל-Tables (שיוך אורח למקום ישיבה ספציפי), ו-SongRequests מקושרת הן לאירוע והן לאורח שהציע את השיר."),
  new Paragraph({ spacing: { after: 240 }, children: [] }),
  dbTableSimple(dbRows),
  new Paragraph({ spacing: { before: 240 }, children: [] }),
  ...imageParagraph("erd.png", 560, "איור 2: תרשים ישויות-קשרים (ERD)"),
];

const numbering = {
  config: [
    {
      reference: "main-bullets",
      levels: [
        { level: 0, format: LevelFormat.BULLET, text: "•", alignment: AlignmentType.RIGHT, style: { paragraph: { indent: { right: 720, hanging: 360 } } } },
        { level: 1, format: LevelFormat.BULLET, text: "◦", alignment: AlignmentType.RIGHT, style: { paragraph: { indent: { right: 1080, hanging: 360 } } } },
      ],
    },
  ],
};

const doc = new Document({
  numbering,
  styles: {
    default: {
      document: { run: { font: FONT, size: 22 } },
      heading1: { run: { font: FONT, size: 32, bold: true, color: "A8676B" }, paragraph: { spacing: { before: 360, after: 180 }, keepNext: true } },
      heading2: { run: { font: FONT, size: 26, bold: true, color: "8A6A6A" }, paragraph: { spacing: { before: 260, after: 140 }, keepNext: true } },
      heading3: { run: { font: FONT, size: 23, bold: true }, paragraph: { spacing: { before: 200, after: 100 }, keepNext: true } },
      title: { run: { font: FONT, size: 56, bold: true }, paragraph: { spacing: { before: 0, after: 200 }, keepNext: true } },
    },
  },
  sections: [
    {
      properties: {
        page: {
          size: { width: 11906, height: 16838 },
          margin: { top: 1134, bottom: 1134, left: 1134, right: 1134 },
        },
      },
      children: [
        ...titlePage,
        ...sec1,
        ...sec2,
        ...sec3,
        new Paragraph({ children: [new PageBreak()] }),
        ...sec4,
        ...sec5,
      ],
    },
  ],
});

Packer.toBuffer(doc).then(buffer => {
  const out = path.join(BASE, "תכנון_ראשוני_WedSpace.docx");
  fs.writeFileSync(out, buffer);
  console.log("WROTE", out, buffer.length, "bytes");
}).catch(err => {
  console.error("BUILD FAILED:", err);
  process.exit(1);
});
