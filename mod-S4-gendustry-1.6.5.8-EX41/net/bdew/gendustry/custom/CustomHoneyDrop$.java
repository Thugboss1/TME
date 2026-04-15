// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom;

import scala.collection.Iterable$;
import scala.MatchError;
import scala.Predef$;
import scala.Predef;
import scala.Tuple2;
import scala.runtime.AbstractFunction1;
import scala.Serializable;
import net.bdew.lib.recipes.gencfg.ConfigSection;
import net.bdew.gendustry.config.Tuning$;
import scala.collection.TraversableOnce;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.IItemColor;
import net.bdew.lib.render.ColorHandlers$;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import scala.Function0;
import scala.Function1;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import scala.runtime.BoxesRunTime;
import scala.Option;
import net.minecraft.item.ItemStack;
import scala.collection.immutable.Map;
import net.bdew.lib.items.BaseItem;

public final class CustomHoneyDrop$ extends BaseItem
{
    public static final CustomHoneyDrop$ MODULE$;
    private final Map<Object, CustomHoneyDrop.HoneyDropInfo> data;
    
    static {
        new CustomHoneyDrop$();
    }
    
    public Map<Object, CustomHoneyDrop.HoneyDropInfo> data() {
        return this.data;
    }
    
    public Option<CustomHoneyDrop.HoneyDropInfo> getData(final ItemStack stack) {
        return (Option<CustomHoneyDrop.HoneyDropInfo>)this.data().get((Object)BoxesRunTime.boxToInteger(stack.func_77952_i()));
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            this.data().withFilter((Function1)new CustomHoneyDrop$$anonfun$getSubItems.CustomHoneyDrop$$anonfun$getSubItems$1()).foreach((Function1)new CustomHoneyDrop$$anonfun$getSubItems.CustomHoneyDrop$$anonfun$getSubItems$2((NonNullList)subItems));
        }
    }
    
    public String func_77667_c(final ItemStack stack) {
        return (String)this.getData(stack).map((Function1)new CustomHoneyDrop$$anonfun$getUnlocalizedName.CustomHoneyDrop$$anonfun$getUnlocalizedName$1()).getOrElse((Function0)new CustomHoneyDrop$$anonfun$getUnlocalizedName.CustomHoneyDrop$$anonfun$getUnlocalizedName$2());
    }
    
    @SideOnly(Side.CLIENT)
    public void registerItemModels() {
        ModelLoader.setCustomMeshDefinition((Item)this, (ItemMeshDefinition)new CustomHoneyDrop$$anon.CustomHoneyDrop$$anon$1());
        ColorHandlers$.MODULE$.register((BaseItem)this, (IItemColor)new CustomHoneyDrop$$anon.CustomHoneyDrop$$anon$2());
    }
    
    private CustomHoneyDrop$() {
        super("honey_drop");
        (MODULE$ = this).func_77627_a(true);
        this.func_77656_e(-1);
        this.data = (Map<Object, CustomHoneyDrop.HoneyDropInfo>)((TraversableOnce)Tuning$.MODULE$.getOrAddSection("HoneyDrops").filterType((Class)ConfigSection.class).map((Function1)new Serializable() {
            public final Tuple2<Object, HoneyDropInfo> apply(final Tuple2<String, ConfigSection> x0$1) {
                if (x0$1 != null) {
                    final String ident = (String)x0$1._1();
                    final ConfigSection cfg = (ConfigSection)x0$1._2();
                    return (Tuple2<Object, HoneyDropInfo>)Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)BoxesRunTime.boxToInteger(cfg.getInt("ID"))), (Object)new HoneyDropInfo(ident, cfg.getColor("PrimaryColor").asRGB(), cfg.getColor("SecondaryColor").asRGB()));
                }
                throw new MatchError((Object)x0$1);
            }
        }, Iterable$.MODULE$.canBuildFrom())).toMap(Predef$.MODULE$.$conforms());
    }
}
