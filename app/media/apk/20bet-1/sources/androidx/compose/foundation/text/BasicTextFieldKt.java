package androidx.compose.foundation.text;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.text.input.TextFieldValue;
import kotlin.Metadata;
/* compiled from: BasicTextField.kt */
@Metadata(d1 = {"\u0000l\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u001aâ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b23\b\u0002\u0010\u001c\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\u001d¢\u0006\u0002\b\u001e¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u001eH\u0007¢\u0006\u0002\u0010\"\u001aì\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010#\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b23\b\u0002\u0010\u001c\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\u001d¢\u0006\u0002\b\u001e¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u001eH\u0007¢\u0006\u0002\u0010$\u001aâ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020%2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b23\b\u0002\u0010\u001c\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\u001d¢\u0006\u0002\b\u001e¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u001eH\u0007¢\u0006\u0002\u0010&\u001aì\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020%2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010#\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b23\b\u0002\u0010\u001c\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\u001d¢\u0006\u0002\b\u001e¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u001eH\u0007¢\u0006\u0002\u0010'¨\u0006(²\u0006\n\u0010)\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020%X\u008a\u008e\u0002"}, d2 = {"BasicTextField", "", "value", "Landroidx/compose/ui/text/input/TextFieldValue;", "onValueChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "readOnly", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "singleLine", "maxLines", "", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "onTextLayout", "Landroidx/compose/ui/text/TextLayoutResult;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "cursorBrush", "Landroidx/compose/ui/graphics/Brush;", "decorationBox", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ParameterName;", "name", "innerTextField", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZILandroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "minLines", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZILandroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "foundation_release", "textFieldValueState", "lastTextValue"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class BasicTextFieldKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:534:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:542:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:549:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void BasicTextField(final java.lang.String r40, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r41, androidx.compose.ui.Modifier r42, boolean r43, boolean r44, androidx.compose.ui.text.TextStyle r45, androidx.compose.foundation.text.KeyboardOptions r46, androidx.compose.foundation.text.KeyboardActions r47, boolean r48, int r49, int r50, androidx.compose.ui.text.input.VisualTransformation r51, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> r52, androidx.compose.foundation.interaction.MutableInteractionSource r53, androidx.compose.ui.graphics.Brush r54, kotlin.jvm.functions.Function3<? super kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r55, androidx.compose.runtime.Composer r56, final int r57, final int r58, final int r59) {
        /*
            Method dump skipped, instructions count: 1299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField(java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.ui.text.TextStyle, androidx.compose.foundation.text.KeyboardOptions, androidx.compose.foundation.text.KeyboardActions, boolean, int, int, androidx.compose.ui.text.input.VisualTransformation, kotlin.jvm.functions.Function1, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.ui.graphics.Brush, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int, int):void");
    }

    public static final TextFieldValue BasicTextField$lambda$2(MutableState<TextFieldValue> mutableState) {
        return mutableState.getValue();
    }

    public static final String BasicTextField$lambda$6(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:297:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:521:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void BasicTextField(final androidx.compose.ui.text.input.TextFieldValue r36, final kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r37, androidx.compose.ui.Modifier r38, boolean r39, boolean r40, androidx.compose.ui.text.TextStyle r41, androidx.compose.foundation.text.KeyboardOptions r42, androidx.compose.foundation.text.KeyboardActions r43, boolean r44, int r45, int r46, androidx.compose.ui.text.input.VisualTransformation r47, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> r48, androidx.compose.foundation.interaction.MutableInteractionSource r49, androidx.compose.ui.graphics.Brush r50, kotlin.jvm.functions.Function3<? super kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r51, androidx.compose.runtime.Composer r52, final int r53, final int r54, final int r55) {
        /*
            Method dump skipped, instructions count: 1095
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField(androidx.compose.ui.text.input.TextFieldValue, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.ui.text.TextStyle, androidx.compose.foundation.text.KeyboardOptions, androidx.compose.foundation.text.KeyboardActions, boolean, int, int, androidx.compose.ui.text.input.VisualTransformation, kotlin.jvm.functions.Function1, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.ui.graphics.Brush, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:257:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:441:? A[RETURN, SYNTHETIC] */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final /* synthetic */ void BasicTextField(final java.lang.String r37, final kotlin.jvm.functions.Function1 r38, androidx.compose.ui.Modifier r39, boolean r40, boolean r41, androidx.compose.ui.text.TextStyle r42, androidx.compose.foundation.text.KeyboardOptions r43, androidx.compose.foundation.text.KeyboardActions r44, boolean r45, int r46, androidx.compose.ui.text.input.VisualTransformation r47, kotlin.jvm.functions.Function1 r48, androidx.compose.foundation.interaction.MutableInteractionSource r49, androidx.compose.ui.graphics.Brush r50, kotlin.jvm.functions.Function3 r51, androidx.compose.runtime.Composer r52, final int r53, final int r54, final int r55) {
        /*
            Method dump skipped, instructions count: 901
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField(java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.ui.text.TextStyle, androidx.compose.foundation.text.KeyboardOptions, androidx.compose.foundation.text.KeyboardActions, boolean, int, androidx.compose.ui.text.input.VisualTransformation, kotlin.jvm.functions.Function1, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.ui.graphics.Brush, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:257:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:441:? A[RETURN, SYNTHETIC] */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final /* synthetic */ void BasicTextField(final androidx.compose.ui.text.input.TextFieldValue r37, final kotlin.jvm.functions.Function1 r38, androidx.compose.ui.Modifier r39, boolean r40, boolean r41, androidx.compose.ui.text.TextStyle r42, androidx.compose.foundation.text.KeyboardOptions r43, androidx.compose.foundation.text.KeyboardActions r44, boolean r45, int r46, androidx.compose.ui.text.input.VisualTransformation r47, kotlin.jvm.functions.Function1 r48, androidx.compose.foundation.interaction.MutableInteractionSource r49, androidx.compose.ui.graphics.Brush r50, kotlin.jvm.functions.Function3 r51, androidx.compose.runtime.Composer r52, final int r53, final int r54, final int r55) {
        /*
            Method dump skipped, instructions count: 901
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField(androidx.compose.ui.text.input.TextFieldValue, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.ui.text.TextStyle, androidx.compose.foundation.text.KeyboardOptions, androidx.compose.foundation.text.KeyboardActions, boolean, int, androidx.compose.ui.text.input.VisualTransformation, kotlin.jvm.functions.Function1, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.ui.graphics.Brush, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int, int):void");
    }
}
