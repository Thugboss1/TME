// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.machine;

import net.bdew.lib.Misc$;
import net.bdew.lib.config.BlockManager;
import net.bdew.lib.recipes.gencfg.ConfigSection;
import scala.Function0;
import scala.reflect.ScalaSignature;
import net.bdew.lib.block.BaseBlock;

@ScalaSignature(bytes = "\u0006\u0001E4Q!\u0001\u0002\u0002\u0002-\u0011q!T1dQ&tWM\u0003\u0002\u0004\t\u00059Q.Y2iS:,'BA\u0003\u0007\u0003\ra\u0017N\u0019\u0006\u0003\u000f!\tAA\u00193fo*\t\u0011\"A\u0002oKR\u001c\u0001!\u0006\u0002\rMM\u0011\u0001!\u0004\t\u0003\u001dEi\u0011a\u0004\u0006\u0002!\u0005)1oY1mC&\u0011!c\u0004\u0002\u0007\u0003:L(+\u001a4\t\u0011Q\u0001!Q1A\u0005\u0002U\tAA\\1nKV\ta\u0003\u0005\u0002\u001859\u0011a\u0002G\u0005\u00033=\ta\u0001\u0015:fI\u00164\u0017BA\u000e\u001d\u0005\u0019\u0019FO]5oO*\u0011\u0011d\u0004\u0005\t=\u0001\u0011\t\u0011)A\u0005-\u0005)a.Y7fA!A\u0001\u0005\u0001B\u0001J\u0003%\u0011%\u0001\bcY>\u001c7nQ8ogR\u0014Xo\u0019;\u0011\u00079\u0011C%\u0003\u0002$\u001f\tAAHY=oC6,g\b\u0005\u0002&M1\u0001A!B\u0014\u0001\u0005\u0004A#!\u0001+\u0012\u0005%b\u0003C\u0001\b+\u0013\tYsBA\u0004O_RD\u0017N\\4\u0011\u00055\u0002T\"\u0001\u0018\u000b\u0005=\"\u0011!\u00022m_\u000e\\\u0017BA\u0019/\u0005%\u0011\u0015m]3CY>\u001c7\u000eC\u00034\u0001\u0011\u0005A'\u0001\u0004=S:LGO\u0010\u000b\u0004k]B\u0004c\u0001\u001c\u0001I5\t!\u0001C\u0003\u0015e\u0001\u0007a\u0003\u0003\u0004!e\u0011\u0005\r!\t\u0005\b_\u0001\u0001\r\u0011\"\u0001;+\u0005!\u0003b\u0002\u001f\u0001\u0001\u0004%\t!P\u0001\nE2|7m[0%KF$\"AP!\u0011\u00059y\u0014B\u0001!\u0010\u0005\u0011)f.\u001b;\t\u000f\t[\u0014\u0011!a\u0001I\u0005\u0019\u0001\u0010J\u0019\t\r\u0011\u0003\u0001\u0015)\u0003%\u0003\u0019\u0011Gn\\2lA!Ia\t\u0001a\u0001\u0002\u0004%\taR\u0001\u0007iVt\u0017N\\4\u0016\u0003!\u0003\"!\u0013(\u000e\u0003)S!a\u0013'\u0002\r\u001d,gn\u00194h\u0015\tiE!A\u0004sK\u000eL\u0007/Z:\n\u0005=S%!D\"p]\u001aLwmU3di&|g\u000eC\u0005R\u0001\u0001\u0007\t\u0019!C\u0001%\u0006QA/\u001e8j]\u001e|F%Z9\u0015\u0005y\u001a\u0006b\u0002\"Q\u0003\u0003\u0005\r\u0001\u0013\u0005\u0007+\u0002\u0001\u000b\u0015\u0002%\u0002\u000fQ,h.\u001b8hA!9q\u000b\u0001a\u0001\n\u0003A\u0016aB3oC\ndW\rZ\u000b\u00023B\u0011aBW\u0005\u00037>\u0011qAQ8pY\u0016\fg\u000eC\u0004^\u0001\u0001\u0007I\u0011\u00010\u0002\u0017\u0015t\u0017M\u00197fI~#S-\u001d\u000b\u0003}}CqA\u0011/\u0002\u0002\u0003\u0007\u0011\f\u0003\u0004b\u0001\u0001\u0006K!W\u0001\tK:\f'\r\\3eA!91\r\u0001b\u0001\n\u0003)\u0012!B7pI&#\u0007BB3\u0001A\u0003%a#\u0001\u0004n_\u0012LE\r\t\u0005\u0006O\u0002!\t\u0001[\u0001\te\u0016<'\t\\8dWR\u0011a(\u001b\u0005\u0006U\u001a\u0004\ra[\u0001\u0007E2|7m[:\u0011\u00051|W\"A7\u000b\u00059$\u0011AB2p]\u001aLw-\u0003\u0002q[\na!\t\\8dW6\u000bg.Y4fe\u0002")
public abstract class Machine<T extends BaseBlock>
{
    private final String name;
    private final Function0<T> blockConstruct;
    private T block;
    private ConfigSection tuning;
    private boolean enabled;
    private final String modId;
    
    public String name() {
        return this.name;
    }
    
    public T block() {
        return this.block;
    }
    
    public void block_$eq(final T x$1) {
        this.block = x$1;
    }
    
    public ConfigSection tuning() {
        return this.tuning;
    }
    
    public void tuning_$eq(final ConfigSection x$1) {
        this.tuning = x$1;
    }
    
    public boolean enabled() {
        return this.enabled;
    }
    
    public void enabled_$eq(final boolean x$1) {
        this.enabled = x$1;
    }
    
    public String modId() {
        return this.modId;
    }
    
    public void regBlock(final BlockManager blocks) {
        this.block_$eq((BaseBlock)this.blockConstruct.apply());
        blocks.regBlock(this.block(), blocks.regBlock$default$2());
    }
    
    public Machine(final String name, final Function0<T> blockConstruct) {
        this.name = name;
        this.blockConstruct = blockConstruct;
        this.block = null;
        this.enabled = false;
        this.modId = Misc$.MODULE$.getActiveModId();
    }
}
