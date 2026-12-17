const fs = require("fs");
const raw = fs.readFileSync(process.argv[2], "utf8");
const data = JSON.parse(raw);
const tab = data.content.tabs[0].documentTab;
const body = tab.body;
console.log("revisionId:", data.content.revisionId);

for (const el of body.content) {
  const s = el.startIndex ?? 0;
  const e = el.endIndex;
  if (el.paragraph) {
    const p = el.paragraph;
    const style = p.paragraphStyle || {};
    let text = "";
    let hasPageBreak = false;
    let hasInlineImage = false;
    for (const run of p.elements || []) {
      if (run.textRun) text += run.textRun.content;
      if (run.pageBreak) hasPageBreak = true;
      if (run.inlineObjectElement) hasInlineImage = true;
    }
    const tag = style.namedStyleType || "";
    const flags = [hasPageBreak ? "PAGEBREAK" : "", hasInlineImage ? "IMAGE" : ""].filter(Boolean).join(",");
    console.log(`[${s}-${e}] ${tag.padEnd(12)} ${flags.padEnd(10)} "${text.replace(/\n/g, "\\n").slice(0, 70)}"`);
  } else if (el.table) {
    console.log(`[${s}-${e}] TABLE rows=${el.table.rows} cols=${el.table.columns}`);
  } else if (el.sectionBreak) {
    console.log(`[${s}-${e}] SECTION_BREAK`);
  } else {
    console.log(`[${s}-${e}] ${Object.keys(el).join(",")}`);
  }
}
