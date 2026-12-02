import { createReadStream } from "node:fs";
import { createInterface } from "node:readline";

const reader = createInterface({ input: createReadStream(".txt"), crlfDelay: Infinity });

reader.on("line", (line) => {
    let v = { 'r': 6, 'o': 1, 'y': 2, 'g': 3, 'b': 4, 'v': 5 };
    let s = 0;

    for (let i = 0; i < line.length; i++) {
        let cost = v[line.charAt(i)]
        s += cost;

        if (cost < 6) {
            const k = Object.keys(v);
            const vals = Object.values(v);
            const n = cost % vals.length;
            const shif = [...vals.slice(-n), ...vals.slice(0, -n)];
            v = Object.fromEntries(k.map((key, i) => [key, shif[i]]))
        }
    }

    console.log(s);
});