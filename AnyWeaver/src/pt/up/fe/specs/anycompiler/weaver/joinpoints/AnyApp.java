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

import pt.up.fe.specs.anycompiler.ast.AnyNode;
import pt.up.fe.specs.anycompiler.weaver.AnyJoinpoints;
import pt.up.fe.specs.anycompiler.weaver.AnyWeaver;
import pt.up.fe.specs.anycompiler.weaver.abstracts.joinpoints.AApp;
import pt.up.fe.specs.anycompiler.weaver.abstracts.joinpoints.AJoinpoint;

public class AnyApp<Self extends AnyApp<Self>> extends AApp<Self> {

    public AnyApp(AnyNode node, AnyWeaver weaver) {
        super(node, weaver);
    }

    @Override
    public AnyNode getNodeImpl() {
        return (AnyNode) super.getNodeImpl();
    }

    @Override
    public AJoinpoint<?> addAstImpl(AJoinpoint<?> ast) {
        return AnyJoinpoints.create(this.getNodeImpl().addChild(ast.getNodeImpl()), getWeaverEngine());
    }
}
