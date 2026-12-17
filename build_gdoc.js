// Builds the three phases of Docs batchUpdate requests for the WedSpace planning doc.
const fs = require("fs");

const IMG = {
  "01_invitation": { id: "1kazmNE304HZEzd4weThur-vUMTOnHPJw", w: 375, h: 900, pw: 202.5 },
  "02_guest_entry": { id: "1a07d9houVibO_8G1PsAt-QSW2W_s59mT", w: 375, h: 960, pw: 202.5 },
  "03_admin_login": { id: "14WLA8Zu3PkI_LQRuDuAjJfteBjAdx97u", w: 1300, h: 700, pw: 390 },
  "04_dashboard": { id: "1kB2mmkx52IEzsiwKySerKtGSw9hOaW1K", w: 1300, h: 820, pw: 390 },
  "05_guests": { id: "1iFxkU23C74CKFJXpEKM96xoybHHbkDv1", w: 1300, h: 820, pw: 390 },
  "06_seating": { id: "15egvsMQOSO8azExtp-jhybXlu79y8B3P", w: 1300, h: 820, pw: 390 },
  "07_music": { id: "1oAV3-dHoqozArPniIAdAoRhO0zM-JmjY", w: 1300, h: 820, pw: 390 },
  "08_vendors": { id: "1f32VUu6uXnNizsDqcjh0yWPeY223LX6h", w: 1300, h: 820, pw: 390 },
  "09_budget": { id: "1MIuUYn_evevD0IlwuGyfecF_bP817DfJ", w: 1300, h: 820, pw: 390 },
  "10_design_board": { id: "1XBHB6_gfiFT21BDk0JHpGYtW2RFQ03l_", w: 1300, h: 820, pw: 390 },
  "arch": { id: "1mOU_Iy5M5dcb70uPEcGdskCb7ViahN7J", w: 1200, h: 640, pw: 420 },
  "erd": { id: "1vFHl0BeIT43R4JyAJwxNEeqzlHSope8Y", w: 1300, h: 700, pw: 420 },
};
function imgUri(key) {
  return `https://drive.google.com/uc?export=view&id=${IMG[key].id}`;
}
function imgSize(key) {
  const d = IMG[key];
  const ph = Math.round(d.pw * (d.h / d.w) * 100) / 100;
  return { width: { magnitude: d.pw, unit: "PT" }, height: { magnitude: ph, unit: "PT" } };
}

// ---- content model ----
// block types: title, subtitle, h1, h2, body, bullet(start/item/end group handled via arrays), image, caption, table
const blocks = [];
function push(type, text, extra) { blocks.push(Object.assign({ type, text: text || "" }, extra || {})); }

push("title", "מסמך תכנון ראשוני — WedSpace");
push("subtitle", "מערכת לניהול חתונה | סדנה בתכנות מתקדם בשפת Java (20503) | תכלת אורנשטיין | מנחה: ניסים ברעמי");

push("h1", "1. תיאור המערכת מבחינה פונקציונלית");
push("body", "WedSpace הינה מערכת מבוססת-אתר לניהול חתונה, המיועדת לזוג המתחתן (כצד מנהל) ולאורחים המוזמנים לאירוע (כצד אורח). הרעיון למערכת נולד מתוך צורך אישי: בתהליך תכנון חתונה מתגלה שהמידע הרלוונטי — רשימת אורחים, סידורי הושבה, ספקים, תקציב, השראה עיצובית ורשימת השמעה — מפוזר בין כלים נפרדים (קובצי Excel, הודעות וואטסאפ, רשימות על נייר), ללא מקום מרכזי אחד שמאחד את כל התהליך. המערכת נותנת מענה לבעיה זו.");
push("body", "המערכת כוללת שני סוגי משתמשים: מנהל (בני הזוג המארגנים את האירוע, לאחר התחברות) ואורח (ניגש דרך קישור אישי להזמנה, ללא צורך בהרשמה). הפונקציונליות המרכזית מחולקת לעשרה מודולים:");
push("bullet", "עמוד הזמנה (Landing Page) — עמוד נחיתה פתוח לכל מי שמקבל את קישור ההזמנה, ובו פרטי האירוע, ספירה לאחור וכפתור מעבר לאישור הגעה.", { group: "g1" });
push("bullet", "כניסת אורחים — טופס המאפשר לכל אורח לאשר הגעה (כולל מספר מלווים), למלא פרטי קשר, ולהציע שיר לרשימת ההשמעה של הערב.", { group: "g1" });
push("bullet", "כניסת ניהול — מסך התחברות נפרד לבני הזוג/מנהלי האירוע, המוביל ללוח הבקרה הניהולי.", { group: "g1" });
push("bullet", "לוח בקרה (Dashboard) — תצוגת-על של התקדמות ההכנות: אישורי הגעה, ניצול תקציב, ספקים שסגרו ושירים שהוצעו.", { group: "g1" });
push("bullet", "ניהול אורחים — טבלת אורחים עם סינון וחיפוש, סטטוס הגעה ומספר מלווים, וכפתור לשליחת הודעת וואטסאפ מהירה (קישור wa.me מוכן מראש) לכל אורח.", { group: "g1" });
push("bullet", "סידורי הושבה — מסך אינטראקטיבי (גרירה ושחרור) לשיבוץ אורחים לשולחנות, עם בדיקת קיבולת ואזהרה על התנגשויות שיבוץ.", { group: "g1" });
push("bullet", "ניהול מוזיקה — ניהול השירים שהוצעו על-ידי האורחים לצד הוספה ידנית, אישור/דחייה של הצעות, ובניית רשימת ההשמעה הסופית.", { group: "g1" });
push("bullet", "ניהול ספקים — מאגר ספקים לפי קטגוריה, עם סטטוס התקשרות, מחיר וכפתור וואטסאפ לפנייה מהירה.", { group: "g1" });
push("bullet", "רשימת קניות ותקציב — ניהול פריטי רכישה מול תקציב משוער/בפועל, כולל התרעה על חריגה מהתקציב ותרשים פילוח.", { group: "g1" });
push("bullet", "לוח השראה — לוח עיצובים (moodboard) לארגון רעיונות השראה לפי קטגוריה.", { group: "g1" });
push("body", "תיאור מפורט ועיצוב חזותי של כל אחד מהמסכים מופיע בסעיף 4.");

push("h1", "2. טכנולוגיות בהם המערכת תמומש");
push("h2", "שרת (Server) — Java");
push("bullet", "Spring Boot — Spring Web (REST Controllers).", { group: "g2" });
push("bullet", "Spring Data JPA — שכבת גישה לנתונים (ORM).", { group: "g2" });
push("bullet", "Spring Security — אימות והרשאות, הפרדה בין הרשאות מנהל לאורח.", { group: "g2" });
push("bullet", "Maven — ניהול תלויות ובנייה.", { group: "g2" });
push("bullet", "Embedded Tomcat — שרת יישומים מוטמע, מטפל בכל בקשה בת'רד נפרד.", { group: "g2" });
push("h2", "בסיס נתונים");
push("bullet", "MySQL (יחסי), עם נעילה אופטימית (@Version) לטיפול בגישה מקבילית של משתמשים לפעולות קריטיות.", { group: "g3" });
push("h2", "לקוח (Client) — JavaScript");
push("bullet", "React — אפליקציית SPA הפונה לשרת באמצעות קריאות REST (JSON).", { group: "g4" });
push("h2", "בקרת גרסאות");
push("bullet", "Git.", { group: "g5" });
push("h2", "אישור שימוש בטכנולוגיה שאינה Java");
push("body", "בהתאם לדרישות הקורס המאפשרות שילוב טכנולוגיה שאינה Java בתיאום ואישור מול המנחה, מבוקש בזאת לממש את צד הלקוח ב-JavaScript (React), כאשר צד השרת (כל הלוגיקה העסקית והגישה לנתונים) מיושם במלואו ב-Java כ-RESTful Web Service. כך בנויים כיום רוב האתרים בתעשייה, וחשוב שהפרויקט ישקף ארכיטקטורת Client–Server נפוצה זו.");

push("h1", "3. ארכיטקטורת המערכת");
push("body", "המערכת בנויה בארכיטקטורת Client-Server תלת-שכבתית, התואמת את עקרון הפרדת השכבות (תצוגה / לוגיקה עסקית / נתונים) הנדרש בקורס:");
push("bullet", "שכבת תצוגה (View) — אפליקציית React הרצה בדפדפן האורח/המנהל, ואחראית אך ורק על תצוגה ואינטראקציה; אינה ניגשת ישירות לבסיס הנתונים.", { group: "g6" });
push("bullet", "שכבת לוגיקה עסקית (Controllers + Services) — Controllers חושפים REST API ומעבירים את הבקשה לשכבת Services (למשל GuestService, SeatingService, VendorService) שבה מרוכזת הלוגיקה העסקית ואימות הקלט.", { group: "g6" });
push("bullet", "שכבת נתונים (Repositories) — ממשקי Spring Data JPA המבצעים את הגישה בפועל לבסיס הנתונים.", { group: "g6" });
push("body", "טיפול בגישה מקבילית: השרת מטפל בכל בקשה בת'רד נפרד. בפעולות הרגישות לתחרות בין משתמשים (שיבוץ מקום, אישור הגעה כפול) מיושמת נעילה אופטימית (@Version ב-JPA), כך שהבקשה השנייה מזוהה כמתנגשת ומקבלת שגיאה ברורה במקום לדרוס נתונים.");
push("body", "טיפול בחריגות: שגיאות עסקיות (חריגה מקיבולת שולחן, התנגשות שיבוץ, חריגה מהתקציב) מטופלות במרכזיות באמצעות @ControllerAdvice, ומוחזרות ללקוח כהודעת שגיאה ברורה ב-JSON.");
push("image", "arch");
push("caption", "איור 1: תרשים כללי של המערכת");

const screens = [
  ["01_invitation", "4.1 עמוד הזמנה", "עמוד נחיתה פתוח לאורחים — פרטי האירוע, ספירה לאחור וכפתור מעבר לאישור הגעה."],
  ["02_guest_entry", "4.2 כניסת אורחים — אישור הגעה והצעת שיר", "טופס אישור הגעה (כולל מלווים), פרטי קשר, והצעת שיר לרשימת ההשמעה."],
  ["03_admin_login", "4.3 כניסת ניהול", "מסך התחברות למנהלי האירוע (בני הזוג), המוביל ללוח הבקרה."],
  ["04_dashboard", "4.4 לוח בקרה", "תצוגת-על: אישורי הגעה, ניצול תקציב, ספקים שסגרו ושירים שהוצעו."],
  ["05_guests", "4.5 ניהול אורחים", "טבלת אורחים עם סינון, סטטוס הגעה, מלווים וכפתור וואטסאפ לכל אורח."],
  ["06_seating", "4.6 סידורי הושבה", "שיבוץ אורחים לשולחנות בגרירה ושחרור, עם בדיקת קיבולת והתנגשויות."],
  ["07_music", "4.7 ניהול מוזיקה", "אישור/דחייה של שירים שהוצעו על-ידי אורחים, ובניית רשימת ההשמעה הסופית."],
  ["08_vendors", "4.8 ניהול ספקים", "מאגר ספקים לפי קטגוריה, עם סטטוס התקשרות, מחיר וכפתור וואטסאפ."],
  ["09_budget", "4.9 רשימת קניות ותקציב", "פריטי רכישה מול תקציב משוער/בפועל, התרעת חריגה ותרשים פילוח."],
  ["10_design_board", "4.10 לוח השראה", "לוח עיצובים (moodboard) לפי קטגוריה: פרחים, שולחן, חופה, הזמנות, עוגה, תאורה."],
];

push("h1", "4. תיאור המסכים");
for (const [key, title, desc] of screens) {
  push("h2", title);
  push("body", desc);
  push("image", key);
  push("caption", null);
}

push("h1", "5. תיאור בסיס הנתונים");
push("body", "בסיס הנתונים כולל תשע טבלאות. כל הטבלאות (למעט Users) מקושרות ל-WeddingEvent באמצעות event_id. הטבלה SeatingAssignments משמשת טבלת קשר בין Guests ל-Tables, ו-SongRequests מקושרת הן לאירוע והן לאורח שהציע את השיר.");

const dbRows = [
  ["Users", "משתמשי מערכת (בני הזוג / מנהלים)", "id (PK), name, email, password, role"],
  ["WeddingEvent", "אירוע החתונה — הטבלה המרכזית שאליה מתחברות שאר הטבלאות", "id (PK), date, venue, invitation_text, owner_user_id (FK), budget_total"],
  ["Guests", "אורחי האירוע", "id (PK), event_id (FK), first_name, last_name, phone, side, rsvp_status, plus_ones"],
  ["SongRequests", "שירים שהוצעו לאירוע", "id (PK), event_id (FK), guest_id (FK), title, artist, status"],
  ["Tables", "שולחנות באולם", "id (PK), event_id (FK), name, capacity"],
  ["SeatingAssignments", "טבלת קשר בין אורחים לשולחנות", "guest_id (FK), table_id (FK), seat_number"],
  ["Vendors", "ספקים", "id (PK), event_id (FK), category, name, phone, status, price"],
  ["ShoppingItems", "פריטי רכישה ותקציב", "id (PK), event_id (FK), category, name, estimated_cost, actual_cost, purchased"],
  ["DesignIdeas", "רעיונות עיצוב והשראה", "id (PK), event_id (FK), category, title, notes"],
];

push("table", null, { rows: dbRows, header: ["שדות עיקריים", "תיאור", "שם הטבלה"] });
push("image", "erd");
push("caption", "איור 2: תרשים ישויות-קשרים (ERD)");

// ---- phase 1: build plain text + track offsets ----
let cursor = 1; // body starts at index 1
let text = "";
const styleReqs = [];
const headingReqs = [];
const bulletGroups = {}; // group -> {start, end}
const imagePlaceholders = []; // {key, index}
let tableInsertAt = null;
let tableSpec = null;
const captionRanges = [];

function addParagraph(str) {
  const start = cursor;
  text += str + "\n";
  cursor += str.length + 1;
  const end = cursor; // end includes trailing newline
  return { start, end };
}

for (const b of blocks) {
  if (b.type === "title") {
    const r = addParagraph(b.text);
    headingReqs.push({ range: r, named: "TITLE" });
  } else if (b.type === "subtitle") {
    const r = addParagraph(b.text);
    headingReqs.push({ range: r, named: "SUBTITLE" });
  } else if (b.type === "h1") {
    const r = addParagraph(b.text);
    headingReqs.push({ range: r, named: "HEADING_1" });
  } else if (b.type === "h2") {
    const r = addParagraph(b.text);
    headingReqs.push({ range: r, named: "HEADING_2" });
  } else if (b.type === "body") {
    const r = addParagraph(b.text);
    styleReqs.push({ range: r, spaceBelow: 10 });
  } else if (b.type === "bullet") {
    const r = addParagraph(b.text);
    if (!bulletGroups[b.group]) bulletGroups[b.group] = { start: r.start, end: r.end };
    else bulletGroups[b.group].end = r.end;
  } else if (b.type === "image") {
    const r = addParagraph(""); // empty placeholder paragraph
    imagePlaceholders.push({ key: b.text, index: r.start });
  } else if (b.type === "caption") {
    if (b.text) {
      const r = addParagraph(b.text);
      captionRanges.push(r);
    }
  } else if (b.type === "table") {
    const r = addParagraph(""); // placeholder paragraph right before table
    tableInsertAt = r.start; // table will be inserted at this paragraph's start, pushing it down
    tableSpec = b;
  }
}

const bodyEndIndex = cursor; // index right after final \n

// ---- phase 2: style requests ----
const phase2 = [];
// global baseline: RTL + start-alignment over entire range
phase2.push({
  updateParagraphStyle: {
    range: { startIndex: 1, endIndex: bodyEndIndex - 1 },
    paragraphStyle: { direction: "RIGHT_TO_LEFT", alignment: "START" },
    fields: "direction,alignment",
  },
});
// title/subtitle/headings
for (const h of headingReqs) {
  phase2.push({
    updateParagraphStyle: {
      range: { startIndex: h.range.start, endIndex: h.range.end - 1 },
      paragraphStyle: { namedStyleType: h.named },
      fields: "namedStyleType",
    },
  });
}
if (headingReqs[0]) {
  phase2.push({ updateParagraphStyle: { range: { startIndex: headingReqs[0].range.start, endIndex: headingReqs[0].range.end - 1 }, paragraphStyle: { alignment: "CENTER" }, fields: "alignment" } });
  phase2.push({ updateParagraphStyle: { range: { startIndex: headingReqs[1].range.start, endIndex: headingReqs[1].range.end - 1 }, paragraphStyle: { alignment: "CENTER" }, fields: "alignment" } });
}
// body paragraph spacing
for (const s of styleReqs) {
  phase2.push({
    updateParagraphStyle: {
      range: { startIndex: s.range.start, endIndex: s.range.end - 1 },
      paragraphStyle: { spaceBelow: { magnitude: s.spaceBelow, unit: "PT" } },
      fields: "spaceBelow",
    },
  });
}
// bullet groups
for (const g of Object.keys(bulletGroups)) {
  const { start, end } = bulletGroups[g];
  phase2.push({
    createParagraphBullets: {
      range: { startIndex: start, endIndex: end - 1 },
      bulletPreset: "BULLET_DISC_CIRCLE_SQUARE",
    },
  });
  phase2.push({
    updateParagraphStyle: {
      range: { startIndex: start, endIndex: end - 1 },
      paragraphStyle: { spaceBelow: { magnitude: 4, unit: "PT" } },
      fields: "spaceBelow",
    },
  });
}
// captions: center + italic + gray + smaller font
for (const r of captionRanges) {
  phase2.push({
    updateParagraphStyle: {
      range: { startIndex: r.start, endIndex: r.end - 1 },
      paragraphStyle: { alignment: "CENTER", spaceBelow: { magnitude: 14, unit: "PT" } },
      fields: "alignment,spaceBelow",
    },
  });
  phase2.push({
    updateTextStyle: {
      range: { startIndex: r.start, endIndex: r.end - 1 },
      textStyle: { italic: true, fontSize: { magnitude: 9, unit: "PT" }, foregroundColor: { color: { rgbColor: { red: 0.45, green: 0.45, blue: 0.45 } } } },
      fields: "italic,fontSize,foregroundColor",
    },
  });
}
// image placeholder paragraphs: center alignment
for (const p of imagePlaceholders) {
  phase2.push({
    updateParagraphStyle: {
      range: { startIndex: p.index, endIndex: p.index + 1 },
      paragraphStyle: { alignment: "CENTER" },
      fields: "alignment",
    },
  });
}

// ---- phase 3: inserts (images + table), ordered from highest index to lowest ----
const inserts = [];
for (const p of imagePlaceholders) {
  inserts.push({ kind: "image", index: p.index, key: p.key });
}
inserts.push({ kind: "table", index: tableInsertAt });
inserts.sort((a, b) => b.index - a.index);

const phase3 = [];
for (const ins of inserts) {
  if (ins.kind === "image") {
    phase3.push({
      insertInlineImage: {
        location: { index: ins.index },
        uri: imgUri(ins.key),
        objectSize: imgSize(ins.key),
      },
    });
  } else {
    const rows = tableSpec.rows;
    const header = tableSpec.header; // [fields, desc, name] left-to-right
    const R = rows.length + 1, C = 3;
    const i = ins.index;
    phase3.push({ insertTable: { location: { index: i }, rows: R, columns: C } });
    // reset the empty paragraph Google adds after the table to NORMAL_TEXT
    const afterTableIndex = i + 3 + R * (2 * C + 1);
    phase3.push({
      updateParagraphStyle: {
        range: { startIndex: afterTableIndex, endIndex: afterTableIndex + 1 },
        paragraphStyle: { namedStyleType: "NORMAL_TEXT" },
        fields: "namedStyleType",
      },
    });
    // build cell text matrix, row0 = header; columns order left->right: fields, desc, name
    const matrix = [header, ...rows.map(([name, desc, fields]) => [fields, desc, name])];
    const cellInserts = [];
    for (let r = 0; r < R; r++) {
      for (let c = 0; c < C; c++) {
        const cellStart = i + 4 + r * (2 * C + 1) + 2 * c;
        cellInserts.push({ r, c, index: cellStart, text: matrix[r][c] });
      }
    }
    // fill from last cell to first
    cellInserts.sort((a, b) => b.index - a.index);
    for (const cell of cellInserts) {
      phase3.push({ insertText: { location: { index: cell.index }, text: cell.text } });
    }
    // bold header row + RTL/center alignment for all cells (style requests don't shift, order among themselves irrelevant)
    phase3.push({
      updateTextStyle: {
        range: { startIndex: i + 4, endIndex: afterTableIndex - 1 },
        textStyle: { weightedFontFamily: { fontFamily: "Arial", weight: 400 } },
        fields: "weightedFontFamily",
      },
    });
  }
}

fs.writeFileSync("phase1_text.json", JSON.stringify({ text, insertAt: 1, bodyEndIndex }, null, 0));
fs.writeFileSync("phase2_requests.json", JSON.stringify(phase2));
fs.writeFileSync("phase3_requests.json", JSON.stringify(phase3));

console.log("bodyEndIndex (append point = this - 1):", bodyEndIndex);
console.log("text length:", text.length);
console.log("phase2 requests:", phase2.length);
console.log("phase3 requests:", phase3.length);
console.log("image placeholders:", imagePlaceholders.length);
console.log("table insert at:", tableInsertAt);
