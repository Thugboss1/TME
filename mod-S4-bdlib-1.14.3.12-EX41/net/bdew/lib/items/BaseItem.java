// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.items;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import scala.reflect.ScalaSignature;
import net.minecraft.item.Item;

@ScalaSignature(bytes = "\u0006\u000112A!\u0001\u0002\u0001\u0017\tA!)Y:f\u0013R,WN\u0003\u0002\u0004\t\u0005)\u0011\u000e^3ng*\u0011QAB\u0001\u0004Y&\u0014'BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u00192\u0001\u0001\u0007\u0015!\ti!#D\u0001\u000f\u0015\ty\u0001#\u0001\u0003ji\u0016l'BA\t\t\u0003%i\u0017N\\3de\u00064G/\u0003\u0002\u0014\u001d\t!\u0011\n^3n!\t)b#D\u0001\u0003\u0013\t9\"AA\u0007CCN,\u0017\n^3n\u001b&D\u0018N\u001c\u0005\t3\u0001\u0011)\u0019!C\u00015\u0005!a.Y7f+\u0005Y\u0002C\u0001\u000f#\u001d\ti\u0002%D\u0001\u001f\u0015\u0005y\u0012!B:dC2\f\u0017BA\u0011\u001f\u0003\u0019\u0001&/\u001a3fM&\u00111\u0005\n\u0002\u0007'R\u0014\u0018N\\4\u000b\u0005\u0005r\u0002\u0002\u0003\u0014\u0001\u0005\u0003\u0005\u000b\u0011B\u000e\u0002\u000b9\fW.\u001a\u0011\t\u000b!\u0002A\u0011A\u0015\u0002\rqJg.\u001b;?)\tQ3\u0006\u0005\u0002\u0016\u0001!)\u0011d\na\u00017\u0001")
public class BaseItem extends Item implements BaseItemMixin
{
    private final String name;
    private final String modId;
    
    public String modId() {
        return this.modId;
    }
    
    public void net$bdew$lib$items$BaseItemMixin$_setter_$modId_$eq(final String x$1) {
        this.modId = x$1;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerItemModels() {
        BaseItemMixin$class.registerItemModels(this);
    }
    
    public String name() {
        return this.name;
    }
    
    public BaseItem(final String name) {
        this.name = name;
        BaseItemMixin$class.$init$(this);
    }
}
