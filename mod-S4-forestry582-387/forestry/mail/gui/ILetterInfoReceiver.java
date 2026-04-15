// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.gui;

import forestry.api.mail.ITradeStationInfo;
import javax.annotation.Nullable;
import forestry.api.mail.IMailAddress;
import forestry.api.mail.EnumAddressee;

public interface ILetterInfoReceiver
{
    void handleLetterInfoUpdate(final EnumAddressee p0, @Nullable final IMailAddress p1, @Nullable final ITradeStationInfo p2);
}
