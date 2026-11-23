/* ------------------------------------------------------------------
 * Copyright (c) KNIME AG, Zurich, Switzerland
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 * ---------------------------------------------------------------------
 *
 * History
 *   10 Jul 2025 (chaubold): created
 */
package org.knime.pythonportexample.core.node;

import org.knime.node.parameters.legacy.nodeimpl.WebUINodeConfiguration;
import org.knime.node.parameters.legacy.nodeimpl.WebUINodeFactory;
import org.knime.pythonportexample.core.BoundingBoxPortObject;

/**
 * NodeFactory for the BoundingBox Creator Node
 *
 * @author Carsten Haubold, KNIME GmbH, Konstanz, Germany
 */
public class BoundingBoxCreatorNodeFactory extends WebUINodeFactory<BoundingBoxCreatorNodeModel> {
    private static final WebUINodeConfiguration CONFIGURATION = WebUINodeConfiguration.builder() //
        .name("Bounding Box Creator") //
        .icon("node-cog.png") //
        .shortDescription("Creates a BoundingBox with given extent") //
        .fullDescription("""
                Create a BoundingBox by providing the lower and upper bounding values in the dialog
                """) //
        .modelSettingsClass(BoundingBoxCreatorNodeSettings.class) //
        .addOutputPort("Output Bounding Box", BoundingBoxPortObject.TYPE, "Freshly created bounding box") //
        .build();

    /**
     * Default constructor for the node factory.
     */
    public BoundingBoxCreatorNodeFactory() {
        super(CONFIGURATION);
    }

    @Override
    public BoundingBoxCreatorNodeModel createNodeModel() {
        return new BoundingBoxCreatorNodeModel(CONFIGURATION);
    }
}
