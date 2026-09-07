package pt.up.fe.specs.anycompiler.weaver;

import org.lara.langspec2.dsl.WeaverSpec;

/**
 * Weaver specification for the AnyWeaver, translated from the XML specification
 * files (joinPointModel.xml, artifacts.xml and actionModel.xml) into the Java
 * DSL.
 */
public class AnySpec extends WeaverSpec {

    @Override
    public void define() {
        weaverPrefix("Any");
        packageName("pt.up.fe.specs.anycompiler.weaver");
        rootJoinPoint("app");

        // =====================================================================
        // Global attributes and actions (weaver-specific, not in BaseJoinPointSpec)
        // Excludes base contract: dump, joinPointType, node, self, children,
        // descendants, scopeNodes, parent, root, code, line, column, toString,
        // equals, compareNodes, same, instanceOf, insert
        // =====================================================================

        global()
                .attribute("ast", STRING, "String representation of the ast.")
                .attribute("getValue")
                    .tooltip("Gets an attribute with the given name.")
                    .param("name", STRING)
                    .returns(OBJECT)
                .action("replaceWith")
                    .tooltip("Replaces this node with the given node")
                    .param("node", jpRef("joinpoint"))
                    .returns(jpRef("joinpoint"))
                .action("replaceWith")
                    .tooltip("Overload which accepts a string")
                    .param("node", STRING)
                    .returns(jpRef("joinpoint"))
                .action("replaceWith")
                    .tooltip("Overload which accepts a list of join points")
                    .param("node", array(jpRef("joinpoint")))
                    .returns(jpRef("joinpoint"))
                .action("replaceWithStrings")
                    .tooltip("Overload which accepts a list of strings")
                    .param("node", array(STRING))
                    .returns(jpRef("joinpoint"))
                .action("insertBefore")
                    .tooltip("Inserts the given join point before this join point")
                    .param("node", jpRef("joinpoint"))
                    .returns(jpRef("joinpoint"))
                .action("insertBefore")
                    .tooltip("Overload which accepts a string")
                    .param("node", STRING)
                    .returns(jpRef("joinpoint"))
                .action("insertAfter")
                    .tooltip("Inserts the given join point after this join point")
                    .param("node", jpRef("joinpoint"))
                    .returns(jpRef("joinpoint"))
                .action("insertAfter")
                    .tooltip("Overload which accepts a string")
                    .param("code", STRING)
                    .returns(jpRef("joinpoint"))
                .action("detach")
                    .tooltip("Removes the node associated to this joinpoint from the AST")
                    .returns(jpRef("joinpoint"))
                .action("setValue")
                    .tooltip("Sets the value of an attribute, returns the previous set value")
                    .param("name", STRING)
                    .param("value", OBJECT)
                    .returns(OBJECT)
                .action("copy")
                    .tooltip("Performs a copy of the node and its children,  and a shallow copy of attributes")
                    .returns(jpRef("joinpoint"));

        // =====================================================================
        // Join point definitions
        // =====================================================================

        joinPoint("app")
                .tooltip("Top-level node")
                .action("addAst")
                    .tooltip("Adds an AST to the current program, returns the inserted join point")
                    .param("ast", jpRef("joinpoint"))
                    .returns(jpRef("joinpoint"));

        joinPoint("any")
                .tooltip("Any node");
    }
}
