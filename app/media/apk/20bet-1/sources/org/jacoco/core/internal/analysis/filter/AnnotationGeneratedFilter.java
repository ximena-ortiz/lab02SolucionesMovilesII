package org.jacoco.core.internal.analysis.filter;

import java.util.List;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.MethodNode;
/* loaded from: classes4.dex */
public final class AnnotationGeneratedFilter implements IFilter {
    @Override // org.jacoco.core.internal.analysis.filter.IFilter
    public void filter(MethodNode methodNode, IFilterContext iFilterContext, IFilterOutput iFilterOutput) {
        for (String str : iFilterContext.getClassAnnotations()) {
            if (matches(str)) {
                iFilterOutput.ignore(methodNode.instructions.getFirst(), methodNode.instructions.getLast());
                return;
            }
        }
        if (presentIn(methodNode.invisibleAnnotations) || presentIn(methodNode.visibleAnnotations)) {
            iFilterOutput.ignore(methodNode.instructions.getFirst(), methodNode.instructions.getLast());
        }
    }

    private static boolean matches(String str) {
        return str.substring(Math.max(str.lastIndexOf(47), str.lastIndexOf(36)) + 1).contains("Generated");
    }

    private static boolean presentIn(List<AnnotationNode> list) {
        if (list != null) {
            for (AnnotationNode annotationNode : list) {
                if (matches(annotationNode.desc)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
