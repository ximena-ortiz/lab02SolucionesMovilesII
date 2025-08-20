package androidx.compose.compiler.plugins.kotlin.k2;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.kotlin.com.intellij.lang.LighterASTNode;
import org.jetbrains.kotlin.com.intellij.openapi.util.TextRange;
import org.jetbrains.kotlin.com.intellij.psi.PsiElement;
import org.jetbrains.kotlin.com.intellij.util.diff.FlyweightCapableTreeStructure;
import org.jetbrains.kotlin.diagnostics.LightTreePositioningStrategies;
import org.jetbrains.kotlin.diagnostics.LightTreePositioningStrategiesKt;
import org.jetbrains.kotlin.diagnostics.LightTreePositioningStrategy;
import org.jetbrains.kotlin.diagnostics.LightTreePositioningStrategyKt;
import org.jetbrains.kotlin.diagnostics.OffsetsOnlyPositioningStrategy;
import org.jetbrains.kotlin.diagnostics.PositioningStrategies;
import org.jetbrains.kotlin.diagnostics.PositioningStrategy;
import org.jetbrains.kotlin.diagnostics.PositioningStrategyKt;
import org.jetbrains.kotlin.diagnostics.SourceElementPositioningStrategy;
import org.jetbrains.kotlin.lexer.KtTokens;
import org.jetbrains.kotlin.psi.KtNamedDeclaration;
import org.jetbrains.kotlin.psi.KtTryExpression;
/* compiled from: ComposeErrors.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0006¨\u0006\u0010"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/k2/ComposeSourceElementPositioningStrategies;", "", "()V", "DECLARATION_NAME_OR_DEFAULT", "Lorg/jetbrains/kotlin/diagnostics/SourceElementPositioningStrategy;", "getDECLARATION_NAME_OR_DEFAULT", "()Lorg/jetbrains/kotlin/diagnostics/SourceElementPositioningStrategy;", "LIGHT_TREE_TRY_KEYWORD", "Lorg/jetbrains/kotlin/diagnostics/LightTreePositioningStrategy;", "PSI_DECLARATION_NAME_OR_DEFAULT", "Lorg/jetbrains/kotlin/diagnostics/PositioningStrategy;", "Lorg/jetbrains/kotlin/com/intellij/psi/PsiElement;", "PSI_TRY_KEYWORD", "Lorg/jetbrains/kotlin/psi/KtTryExpression;", "TRY_KEYWORD", "getTRY_KEYWORD", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ComposeSourceElementPositioningStrategies {
    private static final SourceElementPositioningStrategy DECLARATION_NAME_OR_DEFAULT;
    public static final ComposeSourceElementPositioningStrategies INSTANCE = new ComposeSourceElementPositioningStrategies();
    private static final LightTreePositioningStrategy LIGHT_TREE_TRY_KEYWORD;
    private static final PositioningStrategy<PsiElement> PSI_DECLARATION_NAME_OR_DEFAULT;
    private static final PositioningStrategy<KtTryExpression> PSI_TRY_KEYWORD;
    private static final SourceElementPositioningStrategy TRY_KEYWORD;

    private ComposeSourceElementPositioningStrategies() {
    }

    static {
        PositioningStrategy<KtTryExpression> positioningStrategy = new PositioningStrategy<KtTryExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.k2.ComposeSourceElementPositioningStrategies$PSI_TRY_KEYWORD$1
            public List<TextRange> mark(KtTryExpression ktTryExpression) {
                PsiElement tryKeyword = ktTryExpression.getTryKeyword();
                if (tryKeyword != null) {
                    return PositioningStrategyKt.markElement(tryKeyword);
                }
                return PositioningStrategies.DEFAULT.mark((PsiElement) ktTryExpression);
            }
        };
        PSI_TRY_KEYWORD = positioningStrategy;
        LightTreePositioningStrategy lightTreePositioningStrategy = new LightTreePositioningStrategy() { // from class: androidx.compose.compiler.plugins.kotlin.k2.ComposeSourceElementPositioningStrategies$LIGHT_TREE_TRY_KEYWORD$1
            public List<TextRange> mark(LighterASTNode lighterASTNode, int i, int i2, FlyweightCapableTreeStructure<LighterASTNode> flyweightCapableTreeStructure) {
                LighterASTNode findChildByType = LightTreePositioningStrategiesKt.findChildByType(flyweightCapableTreeStructure, lighterASTNode, KtTokens.TRY_KEYWORD);
                if (findChildByType == null) {
                    findChildByType = lighterASTNode;
                }
                return LightTreePositioningStrategyKt.markElement(findChildByType, i, i2, flyweightCapableTreeStructure, lighterASTNode);
            }
        };
        LIGHT_TREE_TRY_KEYWORD = lightTreePositioningStrategy;
        PositioningStrategy<PsiElement> positioningStrategy2 = new PositioningStrategy<PsiElement>() { // from class: androidx.compose.compiler.plugins.kotlin.k2.ComposeSourceElementPositioningStrategies$PSI_DECLARATION_NAME_OR_DEFAULT$1
            public List<TextRange> mark(PsiElement psiElement) {
                if (psiElement instanceof KtNamedDeclaration) {
                    return PositioningStrategies.DECLARATION_NAME.mark(psiElement);
                }
                return PositioningStrategies.DEFAULT.mark(psiElement);
            }
        };
        PSI_DECLARATION_NAME_OR_DEFAULT = positioningStrategy2;
        TRY_KEYWORD = new SourceElementPositioningStrategy(lightTreePositioningStrategy, positioningStrategy, (OffsetsOnlyPositioningStrategy) null, 4, (DefaultConstructorMarker) null);
        DECLARATION_NAME_OR_DEFAULT = new SourceElementPositioningStrategy(LightTreePositioningStrategies.INSTANCE.getDECLARATION_NAME(), positioningStrategy2, (OffsetsOnlyPositioningStrategy) null, 4, (DefaultConstructorMarker) null);
    }

    public final SourceElementPositioningStrategy getTRY_KEYWORD() {
        return TRY_KEYWORD;
    }

    public final SourceElementPositioningStrategy getDECLARATION_NAME_OR_DEFAULT() {
        return DECLARATION_NAME_OR_DEFAULT;
    }
}
