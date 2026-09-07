import JavaTypes, {
    type JavaClasses,
} from "@specs-feup/lara/api/lara/util/JavaTypes.ts";

// oxlint-disable-next-line typescript/no-namespace
export namespace AnyJavaClasses {
    /* oxlint-disable typescript/no-empty-object-type */
    export interface AnyJoinPoints extends JavaClasses.JavaClass {}
    export interface AnyJpFactory extends JavaClasses.JavaClass {}
    /* oxlint-enable typescript/no-empty-object-type */
}

/**
 * Static variables with class names of Java classes used in the AnyWeaver API.
 *
 */
export default class AnyJavaTypes {
  static get AnyJoinPoints() {
    return JavaTypes.getType(
      "pt.up.fe.specs.anycompiler.weaver.AnyJoinpoints"
    ) as AnyJavaClasses.AnyJoinPoints;
  }

  static get AnyJpFactory() {
    return JavaTypes.getType(
      "pt.up.fe.specs.anycompiler.weaver.AnyJpFactory"
    ) as AnyJavaClasses.AnyJpFactory;
  }
}
