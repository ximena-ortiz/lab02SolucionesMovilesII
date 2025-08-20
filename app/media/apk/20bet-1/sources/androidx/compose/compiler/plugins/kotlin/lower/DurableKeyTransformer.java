package androidx.compose.compiler.plugins.kotlin.lower;

import androidx.compose.compiler.plugins.kotlin.ModuleMetrics;
import androidx.exifinterface.media.ExifInterface;
import com.amplitude.api.Constants;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.jetbrains.kotlin.backend.common.extensions.IrPluginContext;
import org.jetbrains.kotlin.com.intellij.openapi.progress.ProcessCanceledException;
import org.jetbrains.kotlin.ir.IrElement;
import org.jetbrains.kotlin.ir.IrStatement;
import org.jetbrains.kotlin.ir.declarations.IrClass;
import org.jetbrains.kotlin.ir.declarations.IrConstructor;
import org.jetbrains.kotlin.ir.declarations.IrDeclaration;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationOrigin;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationParent;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationWithName;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationsKt;
import org.jetbrains.kotlin.ir.declarations.IrEnumEntry;
import org.jetbrains.kotlin.ir.declarations.IrField;
import org.jetbrains.kotlin.ir.declarations.IrFile;
import org.jetbrains.kotlin.ir.declarations.IrModuleFragment;
import org.jetbrains.kotlin.ir.declarations.IrPackageFragment;
import org.jetbrains.kotlin.ir.declarations.IrProperty;
import org.jetbrains.kotlin.ir.declarations.IrSimpleFunction;
import org.jetbrains.kotlin.ir.declarations.IrValueDeclaration;
import org.jetbrains.kotlin.ir.declarations.IrValueParameter;
import org.jetbrains.kotlin.ir.declarations.IrVariable;
import org.jetbrains.kotlin.ir.expressions.IrBlock;
import org.jetbrains.kotlin.ir.expressions.IrBlockBody;
import org.jetbrains.kotlin.ir.expressions.IrBody;
import org.jetbrains.kotlin.ir.expressions.IrBranch;
import org.jetbrains.kotlin.ir.expressions.IrCall;
import org.jetbrains.kotlin.ir.expressions.IrCatch;
import org.jetbrains.kotlin.ir.expressions.IrComposite;
import org.jetbrains.kotlin.ir.expressions.IrConstructorCall;
import org.jetbrains.kotlin.ir.expressions.IrDelegatingConstructorCall;
import org.jetbrains.kotlin.ir.expressions.IrElseBranch;
import org.jetbrains.kotlin.ir.expressions.IrEnumConstructorCall;
import org.jetbrains.kotlin.ir.expressions.IrExpression;
import org.jetbrains.kotlin.ir.expressions.IrLoop;
import org.jetbrains.kotlin.ir.expressions.IrSetField;
import org.jetbrains.kotlin.ir.expressions.IrSetValue;
import org.jetbrains.kotlin.ir.expressions.IrStatementOrigin;
import org.jetbrains.kotlin.ir.expressions.IrStringConcatenation;
import org.jetbrains.kotlin.ir.expressions.IrTry;
import org.jetbrains.kotlin.ir.expressions.IrVararg;
import org.jetbrains.kotlin.ir.expressions.IrVarargElement;
import org.jetbrains.kotlin.ir.expressions.IrWhen;
import org.jetbrains.kotlin.ir.expressions.impl.IrBranchImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrElseBranchImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrStringConcatenationImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrVarargImpl;
import org.jetbrains.kotlin.ir.types.IrDynamicType;
import org.jetbrains.kotlin.ir.types.IrErrorType;
import org.jetbrains.kotlin.ir.types.IrSimpleType;
import org.jetbrains.kotlin.ir.types.IrType;
import org.jetbrains.kotlin.ir.util.AdditionalIrUtilsKt;
import org.jetbrains.kotlin.ir.util.DeepCopySymbolRemapper;
import org.jetbrains.kotlin.ir.util.IrUtilsKt;
import org.jetbrains.kotlin.ir.visitors.IrElementTransformer;
import org.jetbrains.kotlin.ir.visitors.IrElementTransformerVoidKt;
import org.jetbrains.kotlin.name.FqName;
import org.jetbrains.kotlin.name.Name;
import org.objectweb.asm.signature.SignatureVisitor;
/* compiled from: DurableKeyTransformer.kt */
@Metadata(d1 = {"\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ0\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u000eH\u0004J)\u0010\u0013\u001a\u0002H\u0014\"\u0004\b\u0000\u0010\u00142\u0006\u0010\u0015\u001a\u00020\u000e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0017H\u0004¢\u0006\u0002\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J/\u0010\u001d\u001a\u0002H\u0014\"\u0004\b\u0000\u0010\u00142\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0017H\u0004¢\u0006\u0002\u0010 J!\u0010!\u001a\u0002H\u0014\"\u0004\b\u0000\u0010\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0017H\u0004¢\u0006\u0002\u0010\"J)\u0010!\u001a\u0002H\u0014\"\u0004\b\u0000\u0010\u00142\u0006\u0010\u0015\u001a\u00020\u000e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0017H\u0004¢\u0006\u0002\u0010\u0018J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0016J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0016J\u0010\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0016J\u0010\u0010.\u001a\u00020$2\u0006\u0010%\u001a\u00020/H\u0016J\u0010\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0016J\u0010\u00104\u001a\u00020$2\u0006\u0010%\u001a\u000205H\u0016J\u0010\u00106\u001a\u00020$2\u0006\u0010%\u001a\u000207H\u0016J\u0010\u00108\u001a\u00020$2\u0006\u0010%\u001a\u000209H\u0016J\u0010\u0010:\u001a\u00020;2\u0006\u0010-\u001a\u00020;H\u0016J\u0010\u0010<\u001a\u00020$2\u0006\u0010%\u001a\u00020=H\u0016J\u0010\u0010>\u001a\u0002012\u0006\u00102\u001a\u00020?H\u0016J\u0010\u0010@\u001a\u00020A2\u0006\u00102\u001a\u00020AH\u0016J\u0010\u0010B\u001a\u00020$2\u0006\u0010C\u001a\u00020DH\u0016J\u0010\u0010E\u001a\u00020F2\u0006\u00102\u001a\u00020FH\u0016J\u0010\u0010G\u001a\u0002012\u0006\u00102\u001a\u00020HH\u0016J\u0010\u0010I\u001a\u00020$2\u0006\u0010%\u001a\u00020JH\u0016J\u0010\u0010K\u001a\u00020$2\u0006\u0010%\u001a\u00020LH\u0016J\u0010\u0010M\u001a\u0002012\u0006\u00102\u001a\u00020NH\u0016J\u0010\u0010O\u001a\u00020$2\u0006\u0010%\u001a\u00020PH\u0016J\u0010\u0010Q\u001a\u00020$2\u0006\u0010R\u001a\u00020SH\u0016J\u0010\u0010T\u001a\u0002012\u0006\u00102\u001a\u00020UH\u0016J\u0010\u0010V\u001a\u00020$2\u0006\u0010%\u001a\u00020WH\u0016J\u0010\u0010X\u001a\u0002012\u0006\u00102\u001a\u00020YH\u0016J\u0010\u0010Z\u001a\u00020$2\u0006\u0010%\u001a\u00020[H\u0016J\f\u0010\\\u001a\u00020\u000e*\u00020]H\u0004J\f\u0010^\u001a\u00020\u000e*\u00020_H\u0004J\f\u0010`\u001a\u00020\u000e*\u00020NH\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006a"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/DurableKeyTransformer;", "Landroidx/compose/compiler/plugins/kotlin/lower/AbstractComposeLowering;", "Landroidx/compose/compiler/plugins/kotlin/lower/ModuleLoweringPass;", "keyVisitor", "Landroidx/compose/compiler/plugins/kotlin/lower/DurableKeyVisitor;", "context", "Lorg/jetbrains/kotlin/backend/common/extensions/IrPluginContext;", "symbolRemapper", "Lorg/jetbrains/kotlin/ir/util/DeepCopySymbolRemapper;", "metrics", "Landroidx/compose/compiler/plugins/kotlin/ModuleMetrics;", "(Landroidx/compose/compiler/plugins/kotlin/lower/DurableKeyVisitor;Lorg/jetbrains/kotlin/backend/common/extensions/IrPluginContext;Lorg/jetbrains/kotlin/ir/util/DeepCopySymbolRemapper;Landroidx/compose/compiler/plugins/kotlin/ModuleMetrics;)V", "buildKey", "Lkotlin/Pair;", "", "", "prefix", "pathSeparator", "siblingSeparator", "enter", ExifInterface.GPS_DIRECTION_TRUE, "key", "block", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "lower", "", "module", "Lorg/jetbrains/kotlin/ir/declarations/IrModuleFragment;", "root", "keys", "", "(Ljava/util/Set;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "siblings", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "visitBlock", "Lorg/jetbrains/kotlin/ir/expressions/IrExpression;", "expression", "Lorg/jetbrains/kotlin/ir/expressions/IrBlock;", "visitBlockBody", "Lorg/jetbrains/kotlin/ir/expressions/IrBody;", TtmlNode.TAG_BODY, "Lorg/jetbrains/kotlin/ir/expressions/IrBlockBody;", "visitBranch", "Lorg/jetbrains/kotlin/ir/expressions/IrBranch;", Constants.AMP_PLAN_BRANCH, "visitCall", "Lorg/jetbrains/kotlin/ir/expressions/IrCall;", "visitClass", "Lorg/jetbrains/kotlin/ir/IrStatement;", "declaration", "Lorg/jetbrains/kotlin/ir/declarations/IrClass;", "visitComposite", "Lorg/jetbrains/kotlin/ir/expressions/IrComposite;", "visitConstructorCall", "Lorg/jetbrains/kotlin/ir/expressions/IrConstructorCall;", "visitDelegatingConstructorCall", "Lorg/jetbrains/kotlin/ir/expressions/IrDelegatingConstructorCall;", "visitElseBranch", "Lorg/jetbrains/kotlin/ir/expressions/IrElseBranch;", "visitEnumConstructorCall", "Lorg/jetbrains/kotlin/ir/expressions/IrEnumConstructorCall;", "visitEnumEntry", "Lorg/jetbrains/kotlin/ir/declarations/IrEnumEntry;", "visitFile", "Lorg/jetbrains/kotlin/ir/declarations/IrFile;", "visitLoop", "loop", "Lorg/jetbrains/kotlin/ir/expressions/IrLoop;", "visitPackageFragment", "Lorg/jetbrains/kotlin/ir/declarations/IrPackageFragment;", "visitProperty", "Lorg/jetbrains/kotlin/ir/declarations/IrProperty;", "visitSetField", "Lorg/jetbrains/kotlin/ir/expressions/IrSetField;", "visitSetValue", "Lorg/jetbrains/kotlin/ir/expressions/IrSetValue;", "visitSimpleFunction", "Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", "visitStringConcatenation", "Lorg/jetbrains/kotlin/ir/expressions/IrStringConcatenation;", "visitTry", "aTry", "Lorg/jetbrains/kotlin/ir/expressions/IrTry;", "visitValueParameter", "Lorg/jetbrains/kotlin/ir/declarations/IrValueParameter;", "visitVararg", "Lorg/jetbrains/kotlin/ir/expressions/IrVararg;", "visitVariable", "Lorg/jetbrains/kotlin/ir/declarations/IrVariable;", "visitWhen", "Lorg/jetbrains/kotlin/ir/expressions/IrWhen;", "asJvmFriendlyString", "Lorg/jetbrains/kotlin/name/Name;", "asString", "Lorg/jetbrains/kotlin/ir/types/IrType;", "signatureString", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public class DurableKeyTransformer extends AbstractComposeLowering implements ModuleLoweringPass {
    private final DurableKeyVisitor keyVisitor;

    public DurableKeyTransformer(DurableKeyVisitor durableKeyVisitor, IrPluginContext irPluginContext, DeepCopySymbolRemapper deepCopySymbolRemapper, ModuleMetrics moduleMetrics) {
        super(irPluginContext, deepCopySymbolRemapper, moduleMetrics);
        this.keyVisitor = durableKeyVisitor;
    }

    @Override // androidx.compose.compiler.plugins.kotlin.lower.ModuleLoweringPass
    public void lower(IrModuleFragment irModuleFragment) {
        IrElementTransformerVoidKt.transformChildrenVoid((IrElement) irModuleFragment, this);
    }

    public static /* synthetic */ Pair buildKey$default(DurableKeyTransformer durableKeyTransformer, String str, String str2, String str3, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                str2 = "/";
            }
            if ((i & 4) != 0) {
                str3 = ":";
            }
            return durableKeyTransformer.buildKey(str, str2, str3);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildKey");
    }

    protected final Pair<String, Boolean> buildKey(String str, String str2, String str3) {
        return this.keyVisitor.buildPath(str, str2, str3);
    }

    public final <T> T root(Set<String> set, Function0<? extends T> function0) {
        return (T) this.keyVisitor.root(set, function0);
    }

    public final <T> T enter(String str, Function0<? extends T> function0) {
        return (T) this.keyVisitor.enter(str, function0);
    }

    protected final <T> T siblings(String str, Function0<? extends T> function0) {
        return (T) this.keyVisitor.siblings(str, function0);
    }

    public final <T> T siblings(Function0<? extends T> function0) {
        return (T) this.keyVisitor.siblings(function0);
    }

    protected final String asJvmFriendlyString(Name name) {
        return !name.isSpecial() ? name.getIdentifier() : StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(name.asString(), (char) Typography.less, (char) Typography.dollar, false, 4, (Object) null), (char) Typography.greater, (char) Typography.dollar, false, 4, (Object) null), ' ', (char) SignatureVisitor.SUPER, false, 4, (Object) null);
    }

    public IrStatement visitClass(final IrClass irClass) {
        if (IrUtilsKt.isAnnotationClass(irClass)) {
            return (IrStatement) irClass;
        }
        String asJvmFriendlyString = asJvmFriendlyString(irClass.getName());
        return (IrStatement) siblings("class-" + asJvmFriendlyString, new Function0<IrStatement>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitClass$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrStatement invoke() {
                IrStatement visitClass;
                visitClass = super/*androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering*/.visitClass(irClass);
                return visitClass;
            }
        });
    }

    public IrFile visitFile(final IrFile irFile) {
        try {
            return (IrFile) enter("file-" + ((String) CollectionsKt.last((List<? extends Object>) StringsKt.split$default((CharSequence) irFile.getFileEntry().getName(), new char[]{'/'}, false, 0, 6, (Object) null))), new Function0<IrFile>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitFile$1$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final IrFile invoke() {
                    IrFile visitFile;
                    visitFile = super/*androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering*/.visitFile(irFile);
                    return visitFile;
                }
            });
        } catch (Exception e) {
            String name = IrDeclarationsKt.getName(irFile);
            throw new Exception("IR lowering failed at: " + name, e);
        } catch (ProcessCanceledException e2) {
            throw e2;
        }
    }

    public IrPackageFragment visitPackageFragment(final IrPackageFragment irPackageFragment) {
        FqName fqNameForIrSerialization = AdditionalIrUtilsKt.getFqNameForIrSerialization((IrDeclarationParent) irPackageFragment);
        return (IrPackageFragment) enter("pkg-" + fqNameForIrSerialization, new Function0<IrPackageFragment>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitPackageFragment$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrPackageFragment invoke() {
                IrPackageFragment visitPackageFragment;
                visitPackageFragment = super/*androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering*/.visitPackageFragment(irPackageFragment);
                return visitPackageFragment;
            }
        });
    }

    public IrExpression visitTry(final IrTry irTry) {
        irTry.setTryResult((IrExpression) enter("try", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitTry$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrExpression invoke() {
                return irTry.getTryResult().transform(this, (Object) null);
            }
        }));
        siblings(new Function0<Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitTry$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                final DurableKeyTransformer durableKeyTransformer = this;
                for (final IrCatch irCatch : irTry.getCatches()) {
                    irCatch.setResult((IrExpression) durableKeyTransformer.enter("catch", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitTry$2$1$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final IrExpression invoke() {
                            return irCatch.getResult().transform(durableKeyTransformer, (Object) null);
                        }
                    }));
                }
            }
        });
        irTry.setFinallyExpression((IrExpression) enter("finally", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitTry$3
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrExpression invoke() {
                IrExpression finallyExpression = irTry.getFinallyExpression();
                if (finallyExpression != null) {
                    return finallyExpression.transform(this, (Object) null);
                }
                return null;
            }
        }));
        return (IrExpression) irTry;
    }

    public IrExpression visitDelegatingConstructorCall(final IrDelegatingConstructorCall irDelegatingConstructorCall) {
        IrDeclaration irDeclaration = (IrConstructor) irDelegatingConstructorCall.getSymbol().getOwner();
        if (IrUtilsKt.isAnnotationClass(IrUtilsKt.getParentAsClass(irDeclaration))) {
            return (IrExpression) irDelegatingConstructorCall;
        }
        String asJvmFriendlyString = asJvmFriendlyString(irDeclaration.getName());
        return (IrExpression) enter("call-" + asJvmFriendlyString, new Function0<IrDelegatingConstructorCall>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitDelegatingConstructorCall$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrDelegatingConstructorCall invoke() {
                IrDelegatingConstructorCall irDelegatingConstructorCall2 = irDelegatingConstructorCall;
                DurableKeyTransformer durableKeyTransformer = this;
                final IrDelegatingConstructorCall irDelegatingConstructorCall3 = irDelegatingConstructorCall;
                final DurableKeyTransformer durableKeyTransformer2 = this;
                irDelegatingConstructorCall2.setDispatchReceiver((IrExpression) durableKeyTransformer.enter("$this", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitDelegatingConstructorCall$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrExpression invoke() {
                        IrExpression dispatchReceiver = irDelegatingConstructorCall3.getDispatchReceiver();
                        if (dispatchReceiver != null) {
                            return dispatchReceiver.transform(durableKeyTransformer2, (Object) null);
                        }
                        return null;
                    }
                }));
                IrDelegatingConstructorCall irDelegatingConstructorCall4 = irDelegatingConstructorCall;
                DurableKeyTransformer durableKeyTransformer3 = this;
                final IrDelegatingConstructorCall irDelegatingConstructorCall5 = irDelegatingConstructorCall;
                final DurableKeyTransformer durableKeyTransformer4 = this;
                irDelegatingConstructorCall4.setExtensionReceiver((IrExpression) durableKeyTransformer3.enter("$$this", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitDelegatingConstructorCall$1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrExpression invoke() {
                        IrExpression extensionReceiver = irDelegatingConstructorCall5.getExtensionReceiver();
                        if (extensionReceiver != null) {
                            return extensionReceiver.transform(durableKeyTransformer4, (Object) null);
                        }
                        return null;
                    }
                }));
                int valueArgumentsCount = irDelegatingConstructorCall.getValueArgumentsCount();
                for (final int i = 0; i < valueArgumentsCount; i++) {
                    final IrExpression valueArgument = irDelegatingConstructorCall.getValueArgument(i);
                    if (valueArgument != null) {
                        final IrDelegatingConstructorCall irDelegatingConstructorCall6 = irDelegatingConstructorCall;
                        final DurableKeyTransformer durableKeyTransformer5 = this;
                        this.enter("arg-" + i, new Function0<Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitDelegatingConstructorCall$1.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke  reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                irDelegatingConstructorCall6.putValueArgument(i, valueArgument.transform(durableKeyTransformer5, (Object) null));
                            }
                        });
                    }
                }
                return irDelegatingConstructorCall;
            }
        });
    }

    public IrExpression visitEnumConstructorCall(final IrEnumConstructorCall irEnumConstructorCall) {
        String asJvmFriendlyString = asJvmFriendlyString(irEnumConstructorCall.getSymbol().getOwner().getName());
        return (IrExpression) enter("call-" + asJvmFriendlyString, new Function0<IrEnumConstructorCall>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitEnumConstructorCall$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrEnumConstructorCall invoke() {
                IrEnumConstructorCall irEnumConstructorCall2 = irEnumConstructorCall;
                DurableKeyTransformer durableKeyTransformer = this;
                final IrEnumConstructorCall irEnumConstructorCall3 = irEnumConstructorCall;
                final DurableKeyTransformer durableKeyTransformer2 = this;
                irEnumConstructorCall2.setDispatchReceiver((IrExpression) durableKeyTransformer.enter("$this", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitEnumConstructorCall$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrExpression invoke() {
                        IrExpression dispatchReceiver = irEnumConstructorCall3.getDispatchReceiver();
                        if (dispatchReceiver != null) {
                            return dispatchReceiver.transform(durableKeyTransformer2, (Object) null);
                        }
                        return null;
                    }
                }));
                IrEnumConstructorCall irEnumConstructorCall4 = irEnumConstructorCall;
                DurableKeyTransformer durableKeyTransformer3 = this;
                final IrEnumConstructorCall irEnumConstructorCall5 = irEnumConstructorCall;
                final DurableKeyTransformer durableKeyTransformer4 = this;
                irEnumConstructorCall4.setExtensionReceiver((IrExpression) durableKeyTransformer3.enter("$$this", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitEnumConstructorCall$1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrExpression invoke() {
                        IrExpression extensionReceiver = irEnumConstructorCall5.getExtensionReceiver();
                        if (extensionReceiver != null) {
                            return extensionReceiver.transform(durableKeyTransformer4, (Object) null);
                        }
                        return null;
                    }
                }));
                int valueArgumentsCount = irEnumConstructorCall.getValueArgumentsCount();
                for (final int i = 0; i < valueArgumentsCount; i++) {
                    final IrExpression valueArgument = irEnumConstructorCall.getValueArgument(i);
                    if (valueArgument != null) {
                        final IrEnumConstructorCall irEnumConstructorCall6 = irEnumConstructorCall;
                        final DurableKeyTransformer durableKeyTransformer5 = this;
                        this.enter("arg-" + i, new Function0<Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitEnumConstructorCall$1.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke  reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                irEnumConstructorCall6.putValueArgument(i, valueArgument.transform(durableKeyTransformer5, (Object) null));
                            }
                        });
                    }
                }
                return irEnumConstructorCall;
            }
        });
    }

    public IrExpression visitConstructorCall(final IrConstructorCall irConstructorCall) {
        IrDeclaration irDeclaration = (IrConstructor) irConstructorCall.getSymbol().getOwner();
        if (IrUtilsKt.isAnnotationClass(IrUtilsKt.getParentAsClass(irDeclaration))) {
            return (IrExpression) irConstructorCall;
        }
        String asJvmFriendlyString = asJvmFriendlyString(irDeclaration.getName());
        return (IrExpression) enter("call-" + asJvmFriendlyString, new Function0<IrConstructorCall>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitConstructorCall$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrConstructorCall invoke() {
                IrConstructorCall irConstructorCall2 = irConstructorCall;
                DurableKeyTransformer durableKeyTransformer = this;
                final IrConstructorCall irConstructorCall3 = irConstructorCall;
                final DurableKeyTransformer durableKeyTransformer2 = this;
                irConstructorCall2.setDispatchReceiver((IrExpression) durableKeyTransformer.enter("$this", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitConstructorCall$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrExpression invoke() {
                        IrExpression dispatchReceiver = irConstructorCall3.getDispatchReceiver();
                        if (dispatchReceiver != null) {
                            return dispatchReceiver.transform(durableKeyTransformer2, (Object) null);
                        }
                        return null;
                    }
                }));
                IrConstructorCall irConstructorCall4 = irConstructorCall;
                DurableKeyTransformer durableKeyTransformer3 = this;
                final IrConstructorCall irConstructorCall5 = irConstructorCall;
                final DurableKeyTransformer durableKeyTransformer4 = this;
                irConstructorCall4.setExtensionReceiver((IrExpression) durableKeyTransformer3.enter("$$this", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitConstructorCall$1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrExpression invoke() {
                        IrExpression extensionReceiver = irConstructorCall5.getExtensionReceiver();
                        if (extensionReceiver != null) {
                            return extensionReceiver.transform(durableKeyTransformer4, (Object) null);
                        }
                        return null;
                    }
                }));
                int valueArgumentsCount = irConstructorCall.getValueArgumentsCount();
                for (final int i = 0; i < valueArgumentsCount; i++) {
                    final IrExpression valueArgument = irConstructorCall.getValueArgument(i);
                    if (valueArgument != null) {
                        final IrConstructorCall irConstructorCall6 = irConstructorCall;
                        final DurableKeyTransformer durableKeyTransformer5 = this;
                        this.enter("arg-" + i, new Function0<Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitConstructorCall$1.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke  reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                irConstructorCall6.putValueArgument(i, valueArgument.transform(durableKeyTransformer5, (Object) null));
                            }
                        });
                    }
                }
                return irConstructorCall;
            }
        });
    }

    public IrExpression visitCall(final IrCall irCall) {
        String asJvmFriendlyString = asJvmFriendlyString(irCall.getSymbol().getOwner().getName());
        return (IrExpression) enter("call-" + asJvmFriendlyString, new Function0<IrCall>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitCall$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrCall invoke() {
                IrCall irCall2 = irCall;
                DurableKeyTransformer durableKeyTransformer = this;
                final IrCall irCall3 = irCall;
                final DurableKeyTransformer durableKeyTransformer2 = this;
                irCall2.setDispatchReceiver((IrExpression) durableKeyTransformer.enter("$this", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitCall$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrExpression invoke() {
                        IrExpression dispatchReceiver = irCall3.getDispatchReceiver();
                        if (dispatchReceiver != null) {
                            return dispatchReceiver.transform(durableKeyTransformer2, (Object) null);
                        }
                        return null;
                    }
                }));
                IrCall irCall4 = irCall;
                DurableKeyTransformer durableKeyTransformer3 = this;
                final IrCall irCall5 = irCall;
                final DurableKeyTransformer durableKeyTransformer4 = this;
                irCall4.setExtensionReceiver((IrExpression) durableKeyTransformer3.enter("$$this", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitCall$1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrExpression invoke() {
                        IrExpression extensionReceiver = irCall5.getExtensionReceiver();
                        if (extensionReceiver != null) {
                            return extensionReceiver.transform(durableKeyTransformer4, (Object) null);
                        }
                        return null;
                    }
                }));
                int valueArgumentsCount = irCall.getValueArgumentsCount();
                for (final int i = 0; i < valueArgumentsCount; i++) {
                    final IrExpression valueArgument = irCall.getValueArgument(i);
                    if (valueArgument != null) {
                        final IrCall irCall6 = irCall;
                        final DurableKeyTransformer durableKeyTransformer5 = this;
                        this.enter("arg-" + i, new Function0<Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitCall$1.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke  reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                irCall6.putValueArgument(i, valueArgument.transform(durableKeyTransformer5, (Object) null));
                            }
                        });
                    }
                }
                return irCall;
            }
        });
    }

    public IrStatement visitEnumEntry(final IrEnumEntry irEnumEntry) {
        String asJvmFriendlyString = asJvmFriendlyString(irEnumEntry.getName());
        return (IrStatement) enter("entry-" + asJvmFriendlyString, new Function0<IrStatement>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitEnumEntry$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrStatement invoke() {
                IrStatement visitEnumEntry;
                visitEnumEntry = super/*androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering*/.visitEnumEntry(irEnumEntry);
                return visitEnumEntry;
            }
        });
    }

    public IrExpression visitVararg(final IrVararg irVararg) {
        return !(irVararg instanceof IrVarargImpl) ? (IrExpression) irVararg : (IrExpression) enter("vararg", new Function0<IrVarargImpl>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitVararg$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrVarargImpl invoke() {
                IrVararg irVararg2 = irVararg;
                final DurableKeyTransformer durableKeyTransformer = this;
                int i = 0;
                for (Object obj : irVararg.getElements()) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final IrVarargElement irVarargElement = (IrVarargElement) obj;
                    irVararg2.getElements().set(i, durableKeyTransformer.enter(String.valueOf(i), new Function0<IrVarargElement>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitVararg$1$1$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final IrVarargElement invoke() {
                            IrVarargElement transform = irVarargElement.transform(durableKeyTransformer, (Object) null);
                            Intrinsics.checkNotNull(transform, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.expressions.IrVarargElement");
                            return transform;
                        }
                    }));
                    i = i2;
                }
                return irVararg;
            }
        });
    }

    public final String asString(IrType irType) {
        if (irType instanceof IrDynamicType) {
            return "dynamic";
        }
        if (irType instanceof IrErrorType) {
            return "IrErrorType";
        }
        if (irType instanceof IrSimpleType) {
            IrDeclarationWithName owner = ((IrSimpleType) irType).getClassifier().getOwner();
            Intrinsics.checkNotNull(owner, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.declarations.IrDeclarationWithName");
            return owner.getName().asString();
        }
        String simpleName = irType.getClass().getSimpleName();
        return "{" + simpleName + " " + irType + "}";
    }

    public final String signatureString(IrSimpleFunction irSimpleFunction) {
        StringBuilder sb = new StringBuilder();
        IrValueParameter extensionReceiverParameter = irSimpleFunction.getExtensionReceiverParameter();
        if (extensionReceiverParameter != null) {
            sb.append(asString(extensionReceiverParameter.getType()));
            sb.append(".");
        }
        sb.append(asJvmFriendlyString(irSimpleFunction.getName()));
        sb.append('(');
        sb.append(CollectionsKt.joinToString$default(irSimpleFunction.getValueParameters(), ",", null, null, 0, null, new Function1<IrValueParameter, CharSequence>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$signatureString$1$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(IrValueParameter irValueParameter) {
                return DurableKeyTransformer.this.asString(irValueParameter.getType());
            }
        }, 30, null));
        sb.append(')');
        sb.append(asString(irSimpleFunction.getReturnType()));
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    public IrStatement visitSimpleFunction(final IrSimpleFunction irSimpleFunction) {
        String signatureString = signatureString(irSimpleFunction);
        return (IrStatement) enter("fun-" + signatureString, new Function0<IrStatement>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitSimpleFunction$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrStatement invoke() {
                IrStatement visitSimpleFunction;
                visitSimpleFunction = super/*androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering*/.visitSimpleFunction(irSimpleFunction);
                return visitSimpleFunction;
            }
        });
    }

    public IrExpression visitLoop(final IrLoop irLoop) {
        IrStatementOrigin origin = irLoop.getOrigin();
        return Intrinsics.areEqual(origin, IrStatementOrigin.WHILE_LOOP.INSTANCE) ? true : Intrinsics.areEqual(origin, IrStatementOrigin.FOR_LOOP_INNER_WHILE.INSTANCE) ? (IrExpression) enter("loop", new Function0<IrLoop>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitLoop$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrLoop invoke() {
                IrLoop irLoop2 = irLoop;
                DurableKeyTransformer durableKeyTransformer = this;
                final IrLoop irLoop3 = irLoop;
                final DurableKeyTransformer durableKeyTransformer2 = this;
                irLoop2.setBody((IrExpression) durableKeyTransformer.enter(TtmlNode.TAG_BODY, new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitLoop$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrExpression invoke() {
                        IrExpression body = irLoop3.getBody();
                        if (body != null) {
                            return body.transform(durableKeyTransformer2, (Object) null);
                        }
                        return null;
                    }
                }));
                return irLoop;
            }
        }) : (IrExpression) enter("loop", new Function0<IrLoop>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitLoop$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrLoop invoke() {
                IrLoop irLoop2 = irLoop;
                DurableKeyTransformer durableKeyTransformer = this;
                final IrLoop irLoop3 = irLoop;
                final DurableKeyTransformer durableKeyTransformer2 = this;
                irLoop2.setCondition((IrExpression) durableKeyTransformer.enter("cond", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitLoop$2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrExpression invoke() {
                        return irLoop3.getCondition().transform(durableKeyTransformer2, (Object) null);
                    }
                }));
                IrLoop irLoop4 = irLoop;
                DurableKeyTransformer durableKeyTransformer3 = this;
                final IrLoop irLoop5 = irLoop;
                final DurableKeyTransformer durableKeyTransformer4 = this;
                irLoop4.setBody((IrExpression) durableKeyTransformer3.enter(TtmlNode.TAG_BODY, new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitLoop$2.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrExpression invoke() {
                        IrExpression body = irLoop5.getBody();
                        if (body != null) {
                            return body.transform(durableKeyTransformer4, (Object) null);
                        }
                        return null;
                    }
                }));
                return irLoop;
            }
        });
    }

    public IrExpression visitStringConcatenation(final IrStringConcatenation irStringConcatenation) {
        return !(irStringConcatenation instanceof IrStringConcatenationImpl) ? (IrExpression) irStringConcatenation : (IrExpression) enter("str", new Function0<IrStringConcatenationImpl>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitStringConcatenation$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrStringConcatenationImpl invoke() {
                DurableKeyTransformer durableKeyTransformer = DurableKeyTransformer.this;
                final IrStringConcatenation irStringConcatenation2 = irStringConcatenation;
                final DurableKeyTransformer durableKeyTransformer2 = DurableKeyTransformer.this;
                return (IrStringConcatenationImpl) durableKeyTransformer.siblings(new Function0<IrStringConcatenationImpl>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitStringConcatenation$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrStringConcatenationImpl invoke() {
                        IrStringConcatenation irStringConcatenation3 = irStringConcatenation2;
                        final DurableKeyTransformer durableKeyTransformer3 = durableKeyTransformer2;
                        int i = 0;
                        for (Object obj : irStringConcatenation2.getArguments()) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            final IrExpression irExpression = (IrExpression) obj;
                            irStringConcatenation3.getArguments().set(i, durableKeyTransformer3.enter(String.valueOf(i), new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitStringConcatenation$1$1$1$1
                                /* JADX INFO: Access modifiers changed from: package-private */
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final IrExpression invoke() {
                                    return irExpression.transform(durableKeyTransformer3, (Object) null);
                                }
                            }));
                            i = i2;
                        }
                        return irStringConcatenation2;
                    }
                });
            }
        });
    }

    public IrExpression visitWhen(final IrWhen irWhen) {
        IrStatementOrigin origin = irWhen.getOrigin();
        if (Intrinsics.areEqual(origin, IrStatementOrigin.ANDAND.INSTANCE)) {
            irWhen.getBranches().set(0, ((IrBranch) irWhen.getBranches().get(0)).transform((IrElementTransformer) this, (Object) null));
            return (IrExpression) irWhen;
        } else if (!Intrinsics.areEqual(origin, IrStatementOrigin.OROR.INSTANCE)) {
            return Intrinsics.areEqual(origin, IrStatementOrigin.IF.INSTANCE) ? (IrExpression) siblings("if", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitWhen$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final IrExpression invoke() {
                    IrExpression visitWhen;
                    visitWhen = super/*androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering*/.visitWhen(irWhen);
                    return visitWhen;
                }
            }) : (IrExpression) siblings("when", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitWhen$2
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final IrExpression invoke() {
                    IrExpression visitWhen;
                    visitWhen = super/*androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering*/.visitWhen(irWhen);
                    return visitWhen;
                }
            });
        } else {
            irWhen.getBranches().set(1, ((IrBranch) irWhen.getBranches().get(1)).transform((IrElementTransformer) this, (Object) null));
            return (IrExpression) irWhen;
        }
    }

    public IrStatement visitValueParameter(final IrValueParameter irValueParameter) {
        String asJvmFriendlyString = asJvmFriendlyString(irValueParameter.getName());
        return (IrStatement) enter("param-" + asJvmFriendlyString, new Function0<IrStatement>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitValueParameter$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrStatement invoke() {
                IrStatement visitValueParameter;
                visitValueParameter = super/*androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering*/.visitValueParameter(irValueParameter);
                return visitValueParameter;
            }
        });
    }

    public IrElseBranch visitElseBranch(final IrElseBranch irElseBranch) {
        return new IrElseBranchImpl(irElseBranch.getStartOffset(), irElseBranch.getEndOffset(), irElseBranch.getCondition(), (IrExpression) enter("else", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitElseBranch$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrExpression invoke() {
                return irElseBranch.getResult().transform(this, (Object) null);
            }
        }));
    }

    public IrBranch visitBranch(final IrBranch irBranch) {
        return new IrBranchImpl(irBranch.getStartOffset(), irBranch.getEndOffset(), (IrExpression) enter("cond", new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitBranch$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrExpression invoke() {
                return irBranch.getCondition().transform(this, (Object) null);
            }
        }), (IrExpression) enter(Constants.AMP_PLAN_BRANCH, new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitBranch$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrExpression invoke() {
                return irBranch.getResult().transform(this, (Object) null);
            }
        }));
    }

    public IrExpression visitComposite(final IrComposite irComposite) {
        return (IrExpression) siblings(new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitComposite$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrExpression invoke() {
                IrExpression visitComposite;
                visitComposite = super/*androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering*/.visitComposite(irComposite);
                return visitComposite;
            }
        });
    }

    public IrExpression visitBlock(final IrBlock irBlock) {
        IrStatementOrigin origin = irBlock.getOrigin();
        if (Intrinsics.areEqual(origin, IrStatementOrigin.FOR_LOOP.INSTANCE) ? true : Intrinsics.areEqual(origin, IrStatementOrigin.FOR_LOOP_INNER_WHILE.INSTANCE)) {
            List statements = irBlock.getStatements();
            IrStatement transform = ((IrStatement) irBlock.getStatements().get(1)).transform((IrElementTransformer) this, (Object) null);
            Intrinsics.checkNotNull(transform, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.IrStatement");
            statements.set(1, transform);
            return (IrExpression) irBlock;
        }
        return (IrExpression) siblings(new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitBlock$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrExpression invoke() {
                IrExpression visitBlock;
                visitBlock = super/*androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering*/.visitBlock(irBlock);
                return visitBlock;
            }
        });
    }

    public IrExpression visitSetValue(final IrSetValue irSetValue) {
        IrValueDeclaration owner = irSetValue.getSymbol().getOwner();
        Name name = owner.getName();
        IrDeclarationOrigin origin = owner.getOrigin();
        if (!Intrinsics.areEqual(origin, IrDeclarationOrigin.FOR_LOOP_IMPLICIT_VARIABLE.INSTANCE) && !Intrinsics.areEqual(origin, IrDeclarationOrigin.IR_TEMPORARY_VARIABLE.INSTANCE) && !Intrinsics.areEqual(origin, IrDeclarationOrigin.FOR_LOOP_VARIABLE.INSTANCE)) {
            return (IrExpression) enter("set-" + name, new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitSetValue$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final IrExpression invoke() {
                    IrExpression visitSetValue;
                    visitSetValue = super/*androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering*/.visitSetValue(irSetValue);
                    return visitSetValue;
                }
            });
        }
        return (IrExpression) irSetValue;
    }

    public IrExpression visitSetField(final IrSetField irSetField) {
        Name name = irSetField.getSymbol().getOwner().getName();
        return (IrExpression) enter("set-" + name, new Function0<IrExpression>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitSetField$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrExpression invoke() {
                IrExpression visitSetField;
                visitSetField = super/*androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering*/.visitSetField(irSetField);
                return visitSetField;
            }
        });
    }

    public IrBody visitBlockBody(final IrBlockBody irBlockBody) {
        return (IrBody) siblings(new Function0<IrBody>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitBlockBody$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrBody invoke() {
                IrBody visitBlockBody;
                visitBlockBody = super/*androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering*/.visitBlockBody(irBlockBody);
                return visitBlockBody;
            }
        });
    }

    public IrStatement visitVariable(final IrVariable irVariable) {
        String asJvmFriendlyString = asJvmFriendlyString(irVariable.getName());
        return (IrStatement) enter("val-" + asJvmFriendlyString, new Function0<IrStatement>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitVariable$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrStatement invoke() {
                IrStatement visitVariable;
                visitVariable = super/*androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLowering*/.visitVariable(irVariable);
                return visitVariable;
            }
        });
    }

    public IrStatement visitProperty(final IrProperty irProperty) {
        final IrField backingField = irProperty.getBackingField();
        final IrSimpleFunction getter = irProperty.getGetter();
        final IrSimpleFunction setter = irProperty.getSetter();
        String asJvmFriendlyString = asJvmFriendlyString(irProperty.getName());
        return (IrStatement) enter("val-" + asJvmFriendlyString, new Function0<IrProperty>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitProperty$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final IrProperty invoke() {
                IrProperty irProperty2 = irProperty;
                IrField irField = backingField;
                IrField transform = irField != null ? irField.transform(this, (Object) null) : null;
                irProperty2.setBackingField(transform instanceof IrField ? transform : null);
                IrProperty irProperty3 = irProperty;
                DurableKeyTransformer durableKeyTransformer = this;
                final IrSimpleFunction irSimpleFunction = getter;
                final DurableKeyTransformer durableKeyTransformer2 = this;
                irProperty3.setGetter((IrSimpleFunction) durableKeyTransformer.enter("get", new Function0<IrSimpleFunction>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitProperty$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrSimpleFunction invoke() {
                        IrSimpleFunction irSimpleFunction2 = irSimpleFunction;
                        IrSimpleFunction transform2 = irSimpleFunction2 != null ? irSimpleFunction2.transform(durableKeyTransformer2, (Object) null) : null;
                        if (transform2 instanceof IrSimpleFunction) {
                            return transform2;
                        }
                        return null;
                    }
                }));
                IrProperty irProperty4 = irProperty;
                DurableKeyTransformer durableKeyTransformer3 = this;
                final IrSimpleFunction irSimpleFunction2 = setter;
                final DurableKeyTransformer durableKeyTransformer4 = this;
                irProperty4.setSetter((IrSimpleFunction) durableKeyTransformer3.enter("set", new Function0<IrSimpleFunction>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer$visitProperty$1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final IrSimpleFunction invoke() {
                        IrSimpleFunction irSimpleFunction3 = irSimpleFunction2;
                        IrSimpleFunction transform2 = irSimpleFunction3 != null ? irSimpleFunction3.transform(durableKeyTransformer4, (Object) null) : null;
                        if (transform2 instanceof IrSimpleFunction) {
                            return transform2;
                        }
                        return null;
                    }
                }));
                return irProperty;
            }
        });
    }
}
