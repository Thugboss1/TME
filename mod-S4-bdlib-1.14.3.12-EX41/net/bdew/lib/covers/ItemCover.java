// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.covers;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001-4q!\u0001\u0002\u0011\u0002\u0007\u00051BA\u0005Ji\u0016l7i\u001c<fe*\u00111\u0001B\u0001\u0007G>4XM]:\u000b\u0005\u00151\u0011a\u00017jE*\u0011q\u0001C\u0001\u0005E\u0012,wOC\u0001\n\u0003\rqW\r^\u0002\u0001'\t\u0001A\u0002\u0005\u0002\u000e!5\taB\u0003\u0002\u0010\t\u0005)\u0011\u000e^3ng&\u0011\u0011C\u0004\u0002\t\u0005\u0006\u001cX-\u0013;f[\")1\u0003\u0001C\u0001)\u00051A%\u001b8ji\u0012\"\u0012!\u0006\t\u0003-ei\u0011a\u0006\u0006\u00021\u0005)1oY1mC&\u0011!d\u0006\u0002\u0005+:LG\u000fC\u0003\u001d\u0001\u0019\u0005Q$\u0001\bjg\u000e{g/\u001a:US\u000e\\\u0017N\\4\u0016\u0003y\u0001\"AF\u0010\n\u0005\u0001:\"a\u0002\"p_2,\u0017M\u001c\u0005\u0006E\u0001!\taI\u0001\ni&\u001c7nQ8wKJ$B!\u0006\u0013+i!)Q%\ta\u0001M\u0005\u0011A/\u001a\t\u0003O!j\u0011AA\u0005\u0003S\t\u0011Q\u0002V5mK\u000e{g/\u001a:bE2,\u0007\"B\u0016\"\u0001\u0004a\u0013\u0001B:jI\u0016\u0004\"!\f\u001a\u000e\u00039R!a\f\u0019\u0002\tU$\u0018\u000e\u001c\u0006\u0003c!\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0005Mr#AC#ok64\u0015mY5oO\")Q'\ta\u0001m\u0005)1m\u001c<feB\u0011qGO\u0007\u0002q)\u0011\u0011\bM\u0001\u0005SR,W.\u0003\u0002<q\tI\u0011\n^3n'R\f7m\u001b\u0005\u0006{\u00011\tAP\u0001\fSN4\u0016\r\\5e)&dW\r\u0006\u0003\u001f\u007f\u0001\u000b\u0005\"B\u0013=\u0001\u00041\u0003\"B\u0016=\u0001\u0004a\u0003\"B\u001b=\u0001\u00041\u0004\"B\"\u0001\t\u0003!\u0015AC2mS\u000e\\7i\u001c<feR)a$\u0012$H\u0011\")QE\u0011a\u0001M!)1F\u0011a\u0001Y!)QG\u0011a\u0001m!)\u0011J\u0011a\u0001\u0015\u00061\u0001\u000f\\1zKJ\u0004\"aS(\u000e\u00031S!!S'\u000b\u00059\u0003\u0014AB3oi&$\u00180\u0003\u0002Q\u0019\naQI\u001c;jif\u0004F.Y=fe\")!\u000b\u0001C\u0001'\u0006\u0001\u0012n]#nSR$\u0018N\\4TS\u001et\u0017\r\u001c\u000b\u0005=Q+f\u000bC\u0003&#\u0002\u0007a\u0005C\u0003,#\u0002\u0007A\u0006C\u00036#\u0002\u0007a\u0007C\u0003Y\u0001\u0011\u0005\u0011,A\u0005p]&s7\u000f^1mYR)aGW.];\")Qe\u0016a\u0001M!)1f\u0016a\u0001Y!)Qg\u0016a\u0001m!)\u0011j\u0016a\u0001=B\u00111jX\u0005\u0003A2\u0013a\"\u00128uSRL\b\u000b\\1zKJl\u0005\u000bC\u0003c\u0001\u0011\u00051-\u0001\u0005p]J+Wn\u001c<f)\t1D\rC\u00036C\u0002\u0007a\u0007C\u0003g\u0001\u0011\u0005q-\u0001\bhKR$\u0015n\u001d9mCfLE/Z7\u0015\tYB\u0017N\u001b\u0005\u0006K\u0015\u0004\rA\n\u0005\u0006W\u0015\u0004\r\u0001\f\u0005\u0006k\u0015\u0004\rA\u000e")
public interface ItemCover
{
    boolean isCoverTicking();
    
    void tickCover(final TileCoverable p0, final EnumFacing p1, final ItemStack p2);
    
    boolean isValidTile(final TileCoverable p0, final EnumFacing p1, final ItemStack p2);
    
    boolean clickCover(final TileCoverable p0, final EnumFacing p1, final ItemStack p2, final EntityPlayer p3);
    
    boolean isEmittingSignal(final TileCoverable p0, final EnumFacing p1, final ItemStack p2);
    
    ItemStack onInstall(final TileCoverable p0, final EnumFacing p1, final ItemStack p2, final EntityPlayerMP p3);
    
    ItemStack onRemove(final ItemStack p0);
    
    ItemStack getDisplayItem(final TileCoverable p0, final EnumFacing p1, final ItemStack p2);
}
