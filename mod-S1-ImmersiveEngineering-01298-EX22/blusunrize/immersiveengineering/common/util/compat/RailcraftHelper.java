// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import net.minecraft.entity.item.EntityMinecart;
import blusunrize.immersiveengineering.api.shader.ShaderCaseMinecart;
import net.minecraft.client.model.ModelBase;
import java.util.Map;
import blusunrize.immersiveengineering.client.models.ModelShaderMinecart;
import net.minecraft.client.model.ModelMinecart;
import java.lang.reflect.Field;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import blusunrize.immersiveengineering.common.Config;
import blusunrize.immersiveengineering.api.tool.RailgunHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;

public class RailcraftHelper extends IECompatModule
{
    @Override
    public void preInit() {
    }
    
    @Override
    public void registerRecipes() {
    }
    
    @Override
    public void init() {
        final Item itemRail = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("railcraft:rail"));
        RailgunHandler.registerProjectileProperties(new ItemStack(itemRail, 1, 0), 10.0, 1.25).setColourMap(new int[][] { { 10790052, 6842472 } });
        RailgunHandler.registerProjectileProperties(new ItemStack(itemRail, 1, 1), 9.0, 1.375).setColourMap(new int[][] { { 10790052, 10790052, 6842472, 14530604, 13209631 }, { 10790052, 10790052, 6842472, 16108589, 14530604 }, { 10790052, 10790052, 6842472, 16108589, 14530604 }, { 10790052, 10790052, 6842472, 14530604, 13209631 } });
        RailgunHandler.registerProjectileProperties(new ItemStack(itemRail, 1, 3), 10.0, 1.0).setColourMap(new int[][] { { 10066329, 10790052, 10790052, 13209631, 13209631, 12223773 } });
        RailgunHandler.registerProjectileProperties(new ItemStack(itemRail, 1, 4), 12.0, 1.375).setColourMap(new int[][] { { 6842472, 8421504, 8421504, 4075104, 4075104, 3220813 } });
        RailgunHandler.registerProjectileProperties(new ItemStack(itemRail, 1, 5), 10.0, 1.0).setColourMap(new int[][] { { 10066329, 10790052, 10790052, 10117171, 10117171, 11036984 } });
        final Item itemRebar = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("railcraft:rebar"));
        final int[][] rebarColourMap = new int[25][];
        rebarColourMap[0] = new int[] { 4859648, 5844736, 5844736, 5844736, 4859648 };
        rebarColourMap[1] = new int[] { 5713408, 6764288, 6764288, 6764288, 5713408 };
        for (int i = 0; i < 8; ++i) {
            rebarColourMap[1 + i * 3] = (rebarColourMap[1 + i * 3 + 1] = rebarColourMap[1]);
            rebarColourMap[1 + i * 3 + 2] = rebarColourMap[0];
        }
        RailgunHandler.registerProjectileProperties(new ItemStack(itemRebar), 10.0, 1.25).setColourMap(rebarColourMap);
        Config.manual_bool.put("literalRailGun", true);
    }
    
    @Override
    public void postInit() {
        if (FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT) {
            try {
                final Class c_CartModelManager = Class.forName("mods.railcraft.client.render.carts.CartModelManager");
                final Field f_modelMinecart = c_CartModelManager.getDeclaredField("modelMinecart");
                f_modelMinecart.setAccessible(true);
                final Field modifiersField = Field.class.getDeclaredField("modifiers");
                modifiersField.setAccessible(true);
                modifiersField.set(f_modelMinecart, f_modelMinecart.getModifiers() & 0xFFFFFFEF);
                final ModelMinecart wrapped = (ModelMinecart)f_modelMinecart.get(null);
                f_modelMinecart.set(null, new ModelShaderMinecart(wrapped));
                modifiersField.set(f_modelMinecart, f_modelMinecart.getModifiers() | 0x10);
                final Field f_modelsCore = c_CartModelManager.getDeclaredField("modelsCore");
                final Map<Class, ModelBase> modelMap = (Map<Class, ModelBase>)f_modelsCore.get(null);
                for (final Map.Entry<Class, ModelBase> e : modelMap.entrySet()) {
                    if (e.getValue().getClass().getName().endsWith("ModelLowSidesMinecart")) {
                        e.setValue((ModelBase)new ModelShaderLowSidesMinecart());
                    }
                }
                ShaderCaseMinecart.invalidMinecartClasses.add((Class<? extends EntityMinecart>)Class.forName("mods.railcraft.common.carts.EntityLocomotive"));
                ShaderCaseMinecart.invalidMinecartClasses.add((Class<? extends EntityMinecart>)Class.forName("mods.railcraft.common.carts.EntityTunnelBore"));
            }
            catch (final Exception e2) {
                e2.printStackTrace();
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public class ModelShaderLowSidesMinecart extends ModelShaderMinecart
    {
        public ModelShaderLowSidesMinecart() {
            super(new ModelMinecart());
            final byte length = 20;
            final byte width = 16;
            final byte yOffset = 4;
            final byte height = 6;
            this.field_78154_a[3] = new ModelRenderer((ModelBase)this, 0, 0);
            this.field_78154_a[4] = new ModelRenderer((ModelBase)this, 0, 0);
            this.field_78154_a[4].field_78809_i = true;
            this.field_78154_a[3].func_78790_a((float)(-length / 2 + 2), (float)(-height - 1), -1.0f, length - 4, (int)height, 2, 0.0f);
            this.field_78154_a[3].func_78793_a(0.0f, (float)yOffset, (float)(-width / 2 + 1));
            this.field_78154_a[4].func_78790_a((float)(-length / 2 + 2), (float)(-height - 1), -1.0f, length - 4, (int)height, 2, 0.0f);
            this.field_78154_a[4].func_78793_a(0.0f, (float)yOffset, (float)(width / 2 - 1));
            this.field_78154_a[3].field_78796_g = 3.1415927f;
            this.sideModelsMirrored[3] = new ModelRenderer((ModelBase)this, 0, 0);
            this.sideModelsMirrored[4] = new ModelRenderer((ModelBase)this, 0, 0);
            this.sideModelsMirrored[4].field_78809_i = true;
            this.sideModelsMirrored[3].func_78790_a((float)(-length / 2 + 2), (float)(-height - 1), -1.0f, length - 4, (int)height, 2, 0.0f);
            this.sideModelsMirrored[3].func_78793_a(0.0f, (float)yOffset, (float)(-width / 2 + 1));
            this.sideModelsMirrored[4].func_78790_a((float)(-length / 2 + 2), (float)(-height - 1), -1.0f, length - 4, (int)height, 2, 0.0f);
            this.sideModelsMirrored[4].func_78793_a(0.0f, (float)yOffset, (float)(width / 2 - 1));
            this.sideModelsMirrored[3].field_78796_g = 3.1415927f;
        }
        
        @Override
        public void func_78088_a(final Entity entity, final float f0, final float f1, final float f2, final float f3, final float f4, final float f5) {
            super.func_78088_a(entity, f0, f1, f2, f3, f4, f5);
        }
    }
}
