package androidx.compose.ui.text.input;

import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
/* compiled from: EditingBuffer.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a%\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"updateRangeAfterDelete", "Landroidx/compose/ui/text/TextRange;", TypedValues.AttributesType.S_TARGET, "deleted", "updateRangeAfterDelete-pWDy79M", "(JJ)J", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class EditingBufferKt {
    /* renamed from: updateRangeAfterDelete-pWDy79M  reason: not valid java name */
    public static final long m5025updateRangeAfterDeletepWDy79M(long j, long j2) {
        int m4856getLengthimpl;
        int m4858getMinimpl = TextRange.m4858getMinimpl(j);
        int m4857getMaximpl = TextRange.m4857getMaximpl(j);
        if (TextRange.m4862intersects5zctL8(j2, j)) {
            if (TextRange.m4850contains5zctL8(j2, j)) {
                m4858getMinimpl = TextRange.m4858getMinimpl(j2);
                m4857getMaximpl = m4858getMinimpl;
            } else {
                if (TextRange.m4850contains5zctL8(j, j2)) {
                    m4856getLengthimpl = TextRange.m4856getLengthimpl(j2);
                } else if (TextRange.m4851containsimpl(j2, m4858getMinimpl)) {
                    m4858getMinimpl = TextRange.m4858getMinimpl(j2);
                    m4856getLengthimpl = TextRange.m4856getLengthimpl(j2);
                } else {
                    m4857getMaximpl = TextRange.m4858getMinimpl(j2);
                }
                m4857getMaximpl -= m4856getLengthimpl;
            }
        } else if (m4857getMaximpl > TextRange.m4858getMinimpl(j2)) {
            m4858getMinimpl -= TextRange.m4856getLengthimpl(j2);
            m4856getLengthimpl = TextRange.m4856getLengthimpl(j2);
            m4857getMaximpl -= m4856getLengthimpl;
        }
        return TextRangeKt.TextRange(m4858getMinimpl, m4857getMaximpl);
    }
}
