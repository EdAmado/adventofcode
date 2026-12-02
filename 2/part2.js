import { createReadStream } from "node:fs";
import { createInterface } from "node:readline";

const reader = createInterface({ input: createReadStream(".txt"), crlfDelay: Infinity });

reader.on("line", (line) => {
    console.log(line.length * 6 - 5);
});