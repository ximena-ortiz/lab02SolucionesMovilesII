package androidx.compose.compiler.plugins.kotlin.k1;

import androidx.compose.compiler.plugins.kotlin.inference.NodeKind;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import org.jetbrains.kotlin.com.intellij.psi.PsiElement;
/* compiled from: ComposableTargetChecker.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/k1/ResolvedPsiParameterReference;", "Landroidx/compose/compiler/plugins/kotlin/k1/InferenceNode;", "element", "Lorg/jetbrains/kotlin/com/intellij/psi/PsiElement;", "type", "Landroidx/compose/compiler/plugins/kotlin/k1/InferenceNodeType;", FirebaseAnalytics.Param.INDEX, "", TtmlNode.RUBY_CONTAINER, "(Lcom/intellij/psi/PsiElement;Landroidx/compose/compiler/plugins/kotlin/k1/InferenceNodeType;ILcom/intellij/psi/PsiElement;)V", "getContainer", "()Lcom/intellij/psi/PsiElement;", "getIndex", "()I", "kind", "Landroidx/compose/compiler/plugins/kotlin/inference/NodeKind;", "getKind", "()Landroidx/compose/compiler/plugins/kotlin/inference/NodeKind;", "getType", "()Landroidx/compose/compiler/plugins/kotlin/k1/InferenceNodeType;", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
final class ResolvedPsiParameterReference extends InferenceNode {
    private final PsiElement container;
    private final int index;
    private final InferenceNodeType type;

    @Override // androidx.compose.compiler.plugins.kotlin.k1.InferenceNode
    public InferenceNodeType getType() {
        return this.type;
    }

    public final int getIndex() {
        return this.index;
    }

    public final PsiElement getContainer() {
        return this.container;
    }

    public ResolvedPsiParameterReference(PsiElement psiElement, InferenceNodeType inferenceNodeType, int i, PsiElement psiElement2) {
        super(psiElement, null);
        this.type = inferenceNodeType;
        this.index = i;
        this.container = psiElement2;
    }

    @Override // androidx.compose.compiler.plugins.kotlin.k1.InferenceNode
    public NodeKind getKind() {
        return NodeKind.ParameterReference;
    }
}
