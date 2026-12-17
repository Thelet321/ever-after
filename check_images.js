const fs = require("fs");
const raw = fs.readFileSync(process.argv[2], "utf8");
console.log("length:", raw.length);
console.log("inlineObjectElement count:", (raw.match(/inlineObjectElement/g) || []).length);
console.log("inlineObjects key present:", raw.includes('"inlineObjects"'));
const data = JSON.parse(raw);
console.log("top-level content keys:", Object.keys(data.content));
console.log("has inlineObjects:", !!data.content.inlineObjects);
if (data.content.inlineObjects) {
  console.log("inlineObjects count:", Object.keys(data.content.inlineObjects).length);
}
