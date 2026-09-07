import path from "path";
import { WeaverLegacyTester } from "@specs-feup/lara/vitest/WeaverLegacyTester.ts";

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
});
