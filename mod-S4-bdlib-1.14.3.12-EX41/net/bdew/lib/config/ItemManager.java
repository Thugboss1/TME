// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.config;

import net.bdew.lib.items.BaseItemMixin;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import scala.Function1;
import scala.collection.immutable.StringOps;
import scala.Function0;
import scala.Predef$;
import net.minecraft.item.Item;
import net.bdew.lib.items.BaseItem;
import net.minecraft.creativetab.CreativeTabs;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u000153A!\u0001\u0002\u0001\u0017\tY\u0011\n^3n\u001b\u0006t\u0017mZ3s\u0015\t\u0019A!\u0001\u0004d_:4\u0017n\u001a\u0006\u0003\u000b\u0019\t1\u0001\\5c\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0014\u0005\u0001a\u0001CA\u0007\u0011\u001b\u0005q!\"A\b\u0002\u000bM\u001c\u0017\r\\1\n\u0005Eq!AB!osJ+g\r\u0003\u0005\u0014\u0001\t\u0005\t\u0015!\u0003\u0015\u0003-\u0019'/Z1uSZ,G+\u00192\u0011\u0005UQR\"\u0001\f\u000b\u0005]A\u0012aC2sK\u0006$\u0018N^3uC\nT!!\u0007\u0005\u0002\u00135Lg.Z2sC\u001a$\u0018BA\u000e\u0017\u00051\u0019%/Z1uSZ,G+\u00192t\u0011\u0015i\u0002\u0001\"\u0001\u001f\u0003\u0019a\u0014N\\5u}Q\u0011q$\t\t\u0003A\u0001i\u0011A\u0001\u0005\u0006'q\u0001\r\u0001\u0006\u0005\u0006G\u0001!\t\u0001J\u0001\u000ee\u0016<7+[7qY\u0016LE/Z7\u0015\u0005\u0015Z\u0003C\u0001\u0014*\u001b\u00059#B\u0001\u0015\u0005\u0003\u0015IG/Z7t\u0013\tQsE\u0001\u0005CCN,\u0017\n^3n\u0011\u0015a#\u00051\u0001.\u0003\u0011q\u0017-\\3\u0011\u00059\ndBA\u00070\u0013\t\u0001d\"\u0001\u0004Qe\u0016$WMZ\u0005\u0003eM\u0012aa\u0015;sS:<'B\u0001\u0019\u000f\u0011\u0015)\u0004\u0001\"\u00017\u0003\u001d\u0011XmZ%uK6,\"a\u000e\u001e\u0015\u0005a2\u0005CA\u001d;\u0019\u0001!Qa\u000f\u001bC\u0002q\u0012\u0011\u0001V\t\u0003{\u0001\u0003\"!\u0004 \n\u0005}r!a\u0002(pi\"Lgn\u001a\t\u0003\u0003\u0012k\u0011A\u0011\u0006\u0003\u0007b\tA!\u001b;f[&\u0011QI\u0011\u0002\u0005\u0013R,W\u000eC\u0003Di\u0001\u0007\u0001\bC\u0003I\u0001\u0011\u0005\u0011*\u0001\u0003m_\u0006$G#\u0001&\u0011\u00055Y\u0015B\u0001'\u000f\u0005\u0011)f.\u001b;")
public class ItemManager
{
    private final CreativeTabs creativeTab;
    
    public BaseItem regSimpleItem(final String name) {
        return this.regItem(new BaseItem(name));
    }
    
    public <T extends Item> T regItem(final T item) {
        Predef$.MODULE$.require(item.getRegistryName() != null, (Function0)new ItemManager$$anonfun$regItem.ItemManager$$anonfun$regItem$1(this));
        Predef$.MODULE$.require(!new StringOps(Predef$.MODULE$.augmentString(item.getRegistryName().func_110623_a())).exists((Function1)new ItemManager$$anonfun$regItem.ItemManager$$anonfun$regItem$3(this)), (Function0)new ItemManager$$anonfun$regItem.ItemManager$$anonfun$regItem$2(this));
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)item);
        item.func_77637_a(this.creativeTab);
        if (FMLCommonHandler.instance().getSide().isClient() && item instanceof BaseItemMixin) {
            ((BaseItemMixin)item).registerItemModels();
        }
        return item;
    }
    
    public void load() {
    }
    
    public ItemManager(final CreativeTabs creativeTab) {
        this.creativeTab = creativeTab;
    }
}
