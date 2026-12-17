const mammoth = require("mammoth");
const path = require("path");
const file = path.join(__dirname, "תכנון_ראשוני_WedSpace.docx");
mammoth.extractRawText({ path: file }).then(res => {
  console.log(res.value);
  if (res.messages.length) {
    console.error("MESSAGES:", JSON.stringify(res.messages, null, 2));
  }
}).catch(e => { console.error("FAILED", e); process.exit(1); });
