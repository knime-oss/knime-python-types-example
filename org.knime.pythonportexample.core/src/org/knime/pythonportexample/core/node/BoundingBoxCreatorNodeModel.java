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

import org.knime.core.node.ExecutionContext;
import org.knime.core.node.InvalidSettingsException;
import org.knime.core.node.port.PortObject;
import org.knime.core.node.port.PortObjectSpec;
import org.knime.node.parameters.legacy.nodeimpl.WebUINodeConfiguration;
import org.knime.node.parameters.legacy.nodeimpl.WebUINodeModel;
import org.knime.pythonportexample.core.BoundingBoxPortObject;
import org.knime.pythonportexample.core.BoundingBoxPortObject.Point3D;
import org.knime.pythonportexample.core.BoundingBoxPortObjectSpec;

/**
 * Simple node model that creates a port object from the configuration in the dialog
 *
 * @author Carsten Haubold, KNIME GmbH, Konstanz, Germany
 */
public class BoundingBoxCreatorNodeModel extends WebUINodeModel<BoundingBoxCreatorNodeSettings> {

    BoundingBoxCreatorNodeModel(final WebUINodeConfiguration configuration) {
        super(configuration, BoundingBoxCreatorNodeSettings.class);
    }

    @Override
    protected PortObject[] execute( //
        final PortObject[] inObjects, //
        final ExecutionContext exec, //
        final BoundingBoxCreatorNodeSettings modelSettings //
    ) throws Exception {
        return new PortObject[]{ //
            new BoundingBoxPortObject( //
                new Point3D(modelSettings.minX, modelSettings.minY, modelSettings.minZ), //
                new Point3D(modelSettings.maxX, modelSettings.maxY, modelSettings.maxZ) //
            ) //
        };
    }

    @Override
    protected PortObjectSpec[] configure(final PortObjectSpec[] inSpecs, final BoundingBoxCreatorNodeSettings modelSettings)
        throws InvalidSettingsException {
        return new PortObjectSpec[] { new BoundingBoxPortObjectSpec() };
    }
}
