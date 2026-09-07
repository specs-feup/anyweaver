import config from "@specs-feup/lara/oxlint.config.ts";
import { defineConfig } from "oxlint";

export default defineConfig({
  extends: [config],
  overrides: [
    {
      // Generated file: the weaver has no default attributes, so the generated
      // DefaultAttributeMap is an empty type literal.
      files: ["api/Joinpoints.ts"],
      rules: { "typescript/no-empty-object-type": "off" },
    },
  ],
});
