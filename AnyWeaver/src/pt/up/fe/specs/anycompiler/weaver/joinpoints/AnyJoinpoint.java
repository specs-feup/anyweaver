/**
 * Copyright 2024 SPeCS.
 * <p>
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file except in compliance with
 * the License. You may obtain a copy of the License at
 * <p>
 * http://www.apache.org/licenses/LICENSE-2.0
 * <p>
 * Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on
 * an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the License for the
 * specific language governing permissions and limitations under the License.
 */

package pt.up.fe.specs.anycompiler.weaver.joinpoints;

import java.util.stream.Stream;

import org.lara.interpreter.weaver.interf.enums.InsertPosition;

import pt.up.fe.specs.anycompiler.ast.AnyNode;
import pt.up.fe.specs.anycompiler.ast.GenericAnyNode;
import pt.up.fe.specs.anycompiler.weaver.AnyJoinpoints;
import pt.up.fe.specs.anycompiler.weaver.AnyWeaver;
import pt.up.fe.specs.anycompiler.weaver.abstracts.joinpoints.AApp;
import pt.up.fe.specs.anycompiler.weaver.abstracts.joinpoints.AJoinpoint;

/**
 * Editable class which contains the implementation shared by all join points.
 * This class will NOT be overwritten by the generator.
 */
public class AnyJoinpoint<Self extends AnyJoinpoint<Self>> extends AJoinpoint<Self> {

    public AnyJoinpoint(AnyNode node, AnyWeaver weaver) {
        super(node, weaver);
    }

    @Override
    public AnyWeaver getWeaverEngine() {
        return (AnyWeaver) super.getWeaverEngine();
    }

    @Override
    public AnyNode getNodeImpl() {
        return (AnyNode) super.getNodeImpl();
    }

    @Override
    public boolean getSameImpl(AJoinpoint<?> other) {
        return this.get_class().equals(other.get_class()) && this.getNodeImpl().equals(other.getNodeImpl());
    }

    @Override
    public boolean getCompareNodesImpl(AJoinpoint<?> aJoinPoint) {
        return this.getNodeImpl().equals(aJoinPoint.getNodeImpl());
    }

    @Override
    public boolean getEqualsImpl(AJoinpoint<?> jp) {
        if (!(jp instanceof AJoinpoint)) {
            return false;
        }

        return this.getSameImpl(jp);
    }

    @Override
    public AApp<?> getRootImpl() {
        return AnyJoinpoints.create(getWeaverEngine().getRootNode(), getWeaverEngine(), AApp.class);
    }

    @Override
    public String getAstImpl() {
        return getNodeImpl().toTree();
    }

    @Override
    public String getCodeImpl() {
        if (getNodeImpl() instanceof GenericAnyNode genericNode) {
            return genericNode.toContentString();
        }

        return getNodeImpl().toString();
    }

    @Override
    public Object getGetValueImpl(String name) {
        return getNodeImpl().getObject(name);
    }

    @Override
    public Object setValueImpl(String name, Object value) {
        return getNodeImpl().putObject(name, value);
    }

    @Override
    public AJoinpoint<?>[] getChildrenImpl() {
        return getNodeImpl().getChildrenStream()
                .map(node -> AnyJoinpoints.create(node, getWeaverEngine()))
                .toArray(size -> new AJoinpoint<?>[size]);
    }

    @Override
    public AJoinpoint<?>[] getDescendantsImpl() {
        return getNodeImpl().getDescendantsStream()
                .map(node -> AnyJoinpoints.create(node, getWeaverEngine()))
                .toArray(size -> new AJoinpoint<?>[size]);
    }

    @Override
    public AJoinpoint<?>[] getScopeNodesImpl() {
        return getChildrenImpl();
    }

    @Override
    public AJoinpoint<?> getParentImpl() {
        return AnyJoinpoints.create(getNodeImpl().getParent(), getWeaverEngine());
    }

    @Override
    public AJoinpoint<?> getJpParent() {
        return getParentImpl();
    }

    @Override
    public Stream<AJoinpoint<?>> getJpChildrenStream() {
        return getNodeImpl().getChildrenStream()
                .map(node -> (AJoinpoint<?>) AnyJoinpoints.create(node, getWeaverEngine()));
    }

    @Override
    public Integer getLineImpl() {
        // The Any AST has no source location information
        return null;
    }

    @Override
    public Integer getColumnImpl() {
        // The Any AST has no source location information
        return null;
    }

    @Override
    public AJoinpoint<?>[] insertImpl(InsertPosition position, String code) {
        return new AJoinpoint<?>[] { switch (position) {
            case BEFORE -> insertBeforeImpl(code);
            case AFTER -> insertAfterImpl(code);
            case REPLACE -> replaceWithImpl(code);
        } };
    }

    @Override
    public AJoinpoint<?>[] insertImpl(InsertPosition position, AJoinpoint<?> node) {
        return new AJoinpoint<?>[] { switch (position) {
            case BEFORE -> insertBeforeImpl(node);
            case AFTER -> insertAfterImpl(node);
            case REPLACE -> replaceWithImpl(node);
        } };
    }

    @Override
    public AJoinpoint<?> copyImpl() {
        return AnyJoinpoints.create(getNodeImpl().copy(), getWeaverEngine());
    }

    // Actions that are not supported by this weaver, same behavior as the
    // default implementations of the old generator

    @Override
    public AJoinpoint<?> detachImpl() {
        throw new UnsupportedOperationException(get_class() + ": Action detach not implemented ");
    }

    @Override
    public AJoinpoint<?> insertBeforeImpl(AJoinpoint<?> node) {
        throw new UnsupportedOperationException(get_class() + ": Action insertBefore not implemented ");
    }

    @Override
    public AJoinpoint<?> insertBeforeImpl(String code) {
        throw new UnsupportedOperationException(get_class() + ": Action insertBefore not implemented ");
    }

    @Override
    public AJoinpoint<?> insertAfterImpl(AJoinpoint<?> node) {
        throw new UnsupportedOperationException(get_class() + ": Action insertAfter not implemented ");
    }

    @Override
    public AJoinpoint<?> insertAfterImpl(String code) {
        throw new UnsupportedOperationException(get_class() + ": Action insertAfter not implemented ");
    }

    @Override
    public AJoinpoint<?> replaceWithImpl(AJoinpoint<?> node) {
        throw new UnsupportedOperationException(get_class() + ": Action replaceWith not implemented ");
    }

    @Override
    public AJoinpoint<?> replaceWithImpl(String node) {
        throw new UnsupportedOperationException(get_class() + ": Action replaceWith not implemented ");
    }

    @Override
    public AJoinpoint<?> replaceWithImpl(AJoinpoint<?>[] node) {
        throw new UnsupportedOperationException(get_class() + ": Action replaceWith not implemented ");
    }

    @Override
    public AJoinpoint<?> replaceWithStringsImpl(String[] node) {
        throw new UnsupportedOperationException(get_class() + ": Action replaceWithStrings not implemented ");
    }
}
