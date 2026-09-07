import path from "path";
import fs from "fs";
import { WeaverLegacyTester } from "@specs-feup/lara/vitest/WeaverLegacyTester.ts";
import JavaTypes from "@specs-feup/lara/api/lara/util/JavaTypes.ts";
import Parsers from "./weaver/Parsers.ts";
import AnyJoinPoints from "./anyweaver/AnyJoinPoints.ts";

/* oxlint-disable vitest/expect-expect */
describe("Legacy Integration Tests", () => {
    function newTester() {
        return new WeaverLegacyTester(
            path.resolve("../AnyWeaver/test-resources/anyweaver/test/weaver")
        )
            .setResultPackage("results")
            .setSrcPackage("src");
    }

    it("Basic", async () => {
        await newTester().test("Srl.js", "srl-ast.json");
    }, 10_000);

    // Regression test: the JS bridge must pass the weaver engine to the Java
    // factory methods, which no longer accept one-argument calls.
    it("creates join points through the JS bridge", () => {
        const src = fs.readFileSync(
            path.resolve("../AnyWeaver/test-resources/anyweaver/test/weaver/src/srl-ast.json"),
            "utf-8",
        );

        const jp = Parsers.json(src);
        expect(jp).toBeDefined();

        const JsonParser = JavaTypes.getType("pt.up.fe.specs.anycompiler.parsers.JsonParser");
        const parser = new JsonParser("type", "children", true);
        const anyNode = parser.parse(src);
        const fromRawNode = AnyJoinPoints.toJoinPoint(anyNode);
        expect(fromRawNode).toBeDefined();
    }, 10_000);
});
