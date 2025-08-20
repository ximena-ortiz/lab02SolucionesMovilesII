package androidx.compose.compiler.plugins.kotlin.lower;

import kotlin.Metadata;
import org.jetbrains.kotlin.ir.declarations.IrClass;
import org.jetbrains.kotlin.ir.declarations.IrConstructor;
import org.jetbrains.kotlin.ir.declarations.IrField;
import org.jetbrains.kotlin.ir.declarations.IrFile;
import org.jetbrains.kotlin.ir.declarations.IrLocalDelegatedProperty;
import org.jetbrains.kotlin.ir.declarations.IrProperty;
import org.jetbrains.kotlin.ir.declarations.IrSimpleFunction;
import org.jetbrains.kotlin.ir.util.DeepCopyIrTreeWithSymbols;
import org.jetbrains.kotlin.ir.util.SymbolRemapper;
import org.jetbrains.kotlin.ir.util.SymbolRenamer;
import org.jetbrains.kotlin.ir.util.TypeRemapper;
/* compiled from: DeepCopyPreservingMetadata.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0010\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u0017H\u0016¨\u0006\u0018"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/DeepCopyPreservingMetadata;", "Lorg/jetbrains/kotlin/ir/util/DeepCopyIrTreeWithSymbols;", "symbolRemapper", "Lorg/jetbrains/kotlin/ir/util/SymbolRemapper;", "typeRemapper", "Lorg/jetbrains/kotlin/ir/util/TypeRemapper;", "symbolRenamer", "Lorg/jetbrains/kotlin/ir/util/SymbolRenamer;", "(Lorg/jetbrains/kotlin/ir/util/SymbolRemapper;Lorg/jetbrains/kotlin/ir/util/TypeRemapper;Lorg/jetbrains/kotlin/ir/util/SymbolRenamer;)V", "visitClass", "Lorg/jetbrains/kotlin/ir/declarations/IrClass;", "declaration", "visitConstructor", "Lorg/jetbrains/kotlin/ir/declarations/IrConstructor;", "visitField", "Lorg/jetbrains/kotlin/ir/declarations/IrField;", "visitFile", "Lorg/jetbrains/kotlin/ir/declarations/IrFile;", "visitLocalDelegatedProperty", "Lorg/jetbrains/kotlin/ir/declarations/IrLocalDelegatedProperty;", "visitProperty", "Lorg/jetbrains/kotlin/ir/declarations/IrProperty;", "visitSimpleFunction", "Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public class DeepCopyPreservingMetadata extends DeepCopyIrTreeWithSymbols {
    public DeepCopyPreservingMetadata(SymbolRemapper symbolRemapper, TypeRemapper typeRemapper, SymbolRenamer symbolRenamer) {
        super(symbolRemapper, typeRemapper, symbolRenamer);
    }

    public IrFile visitFile(IrFile irFile) {
        IrFile visitFile = super.visitFile(irFile);
        visitFile.setMetadata(irFile.getMetadata());
        return visitFile;
    }

    public IrClass visitClass(IrClass irClass) {
        IrClass visitClass = super.visitClass(irClass);
        visitClass.setMetadata(irClass.getMetadata());
        return visitClass;
    }

    public IrConstructor visitConstructor(IrConstructor irConstructor) {
        IrConstructor visitConstructor = super.visitConstructor(irConstructor);
        visitConstructor.setMetadata(irConstructor.getMetadata());
        return visitConstructor;
    }

    @Override // 
    public IrSimpleFunction visitSimpleFunction(IrSimpleFunction irSimpleFunction) {
        IrSimpleFunction visitSimpleFunction = super.visitSimpleFunction(irSimpleFunction);
        visitSimpleFunction.setMetadata(irSimpleFunction.getMetadata());
        return visitSimpleFunction;
    }

    @Override // 
    public IrProperty visitProperty(IrProperty irProperty) {
        IrProperty visitProperty = super.visitProperty(irProperty);
        visitProperty.setMetadata(irProperty.getMetadata());
        return visitProperty;
    }

    public IrField visitField(IrField irField) {
        IrField visitField = super.visitField(irField);
        visitField.setMetadata(irField.getMetadata());
        return visitField;
    }

    public IrLocalDelegatedProperty visitLocalDelegatedProperty(IrLocalDelegatedProperty irLocalDelegatedProperty) {
        IrLocalDelegatedProperty visitLocalDelegatedProperty = super.visitLocalDelegatedProperty(irLocalDelegatedProperty);
        visitLocalDelegatedProperty.setMetadata(irLocalDelegatedProperty.getMetadata());
        return visitLocalDelegatedProperty;
    }
}
