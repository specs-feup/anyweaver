import { WeaverLegacyTester } from "@specs-feup/lara/jest/WeaverLegacyTester.js";
import JavaTypes from "@specs-feup/lara/api/lara/util/JavaTypes.js";
import Parsers from "./weaver/Parsers.js";
import AnyJoinPoints from "./anyweaver/AnyJoinPoints.js";
import path from "path";
import fs from "fs";

// FIXME: Since this is a single test, we can move it to the new test harness instead of using the legacy one.

/* eslint-disable jest/expect-expect */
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
    });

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
    });
});
