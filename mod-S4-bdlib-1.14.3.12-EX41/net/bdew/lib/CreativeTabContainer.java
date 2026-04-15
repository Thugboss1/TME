// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib;

import net.minecraft.item.ItemStack;
import scala.Function0;
import net.minecraft.creativetab.CreativeTabs;
import scala.collection.Seq;
import scala.Predef$;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\r3A!\u0001\u0002\u0001\u0013\t!2I]3bi&4X\rV1c\u0007>tG/Y5oKJT!a\u0001\u0003\u0002\u00071L'M\u0003\u0002\u0006\r\u0005!!\rZ3x\u0015\u00059\u0011a\u00018fi\u000e\u00011C\u0001\u0001\u000b!\tYa\"D\u0001\r\u0015\u0005i\u0011!B:dC2\f\u0017BA\b\r\u0005\u0019\te.\u001f*fM\")\u0011\u0003\u0001C\u0001%\u00051A(\u001b8jiz\"\u0012a\u0005\t\u0003)\u0001i\u0011A\u0001\u0004\u0005-\u0001\u0001qCA\u0002UC\n\u001c\"!\u0006\r\u0011\u0005eqR\"\u0001\u000e\u000b\u0005ma\u0012aC2sK\u0006$\u0018N^3uC\nT!!\b\u0004\u0002\u00135Lg.Z2sC\u001a$\u0018BA\u0010\u001b\u00051\u0019%/Z1uSZ,G+\u00192t\u0011!\tSC!A!\u0002\u0013\u0011\u0013\u0001\u00028b[\u0016\u0004\"a\t\u0014\u000f\u0005-!\u0013BA\u0013\r\u0003\u0019\u0001&/\u001a3fM&\u0011q\u0005\u000b\u0002\u0007'R\u0014\u0018N\\4\u000b\u0005\u0015b\u0001\u0002\u0003\u0016\u0016\u0005\u0003%\u000b\u0011B\u0016\u0002\u0013%\u001cwN\\*uC\u000e\\\u0007cA\u0006-]%\u0011Q\u0006\u0004\u0002\ty\tLh.Y7f}A\u0011qFM\u0007\u0002a)\u0011\u0011\u0007H\u0001\u0005SR,W.\u0003\u00024a\tI\u0011\n^3n'R\f7m\u001b\u0005\u0006#U!\t!\u000e\u000b\u0004maJ\u0004CA\u001c\u0016\u001b\u0005\u0001\u0001\"B\u00115\u0001\u0004\u0011\u0003B\u0002\u00165\t\u0003\u00071\u0006C\u0003<+\u0011\u0005C(\u0001\bhKR$\u0016MY%d_:LE/Z7\u0015\u00039BQA\u0010\u0001\u0005\u0002}\nA!\u001b8jiR\t\u0001\t\u0005\u0002\f\u0003&\u0011!\t\u0004\u0002\u0005+:LG\u000f")
public class CreativeTabContainer
{
    public void init() {
    }
    
    public CreativeTabContainer() {
        BdLib$.MODULE$.logInfo("Loaded creative tabs for %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { Misc$.MODULE$.getActiveModId() }));
    }
    
    public class Tab extends CreativeTabs
    {
        private final Function0<ItemStack> iconStack;
        
        public ItemStack func_78016_d() {
            return (ItemStack)this.iconStack.apply();
        }
        
        public Tab(final String name, final Function0<ItemStack> iconStack) {
            this.iconStack = iconStack;
            if (CreativeTabContainer.this == null) {
                throw null;
            }
            super(name);
        }
    }
}
