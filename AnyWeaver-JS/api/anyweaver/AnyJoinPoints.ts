import { wrapJoinPoint } from "@specs-feup/lara/api/LaraJoinPoint.ts";

import * as Joinpoints from "../Joinpoints.ts";
import AnyJavaTypes from "./AnyJavaTypes.ts";
import Weaver from "@specs-feup/lara/api/weaver/Weaver.ts";

/**
 * Utility methods related with the creation of new join points.
 *
 */
export default class AnyJoinPoints {
  static toJoinPoint(node: unknown): Joinpoints.Joinpoint {
    return wrapJoinPoint(AnyJavaTypes.AnyJoinPoints.createFromLara(node, Weaver.getWeaverEngine()));
  }

  /**
   * Creates a new, empty Any join point.
   *
   * @param kind - The kind of the new join point.
   * @returns The new Any join point.
   */
  static any(kind: string): Joinpoints.Any {
    return wrapJoinPoint(
      AnyJavaTypes.AnyJpFactory.anyNode(Weaver.getWeaverEngine(), kind)
    );
  }
}
