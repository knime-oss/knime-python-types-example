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

import org.knime.node.parameters.NodeParameters;
import org.knime.node.parameters.Widget;

/**
 * The settings of the Bounding Box Creator Node
 *
 * @author Carsten Haubold, KNIME GmbH, Konstanz, Germany
 */
public class BoundingBoxCreatorNodeSettings implements NodeParameters {

    @Widget(title = "Min X", description = "The lower X coordinate of the bounding box")
    double minX = 0;

    @Widget(title = "Min Y", description = "The lower Y coordinate of the bounding box")
    double minY = 0;

    @Widget(title = "Min Z", description = "The lower Z coordinate of the bounding box")
    double minZ = 0;

    @Widget(title = "Max X", description = "The upper X coordinate of the bounding box")
    double maxX = 0;

    @Widget(title = "Max Y", description = "The upper Y coordinate of the bounding box")
    double maxY = 0;

    @Widget(title = "Max Z", description = "The upper Z coordinate of the bounding box")
    double maxZ = 0;
}