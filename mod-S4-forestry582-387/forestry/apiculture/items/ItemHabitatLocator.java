// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.items;

import net.minecraft.client.gui.GuiScreen;
import forestry.apiculture.gui.ContainerHabitatLocator;
import net.minecraft.inventory.Container;
import forestry.apiculture.gui.GuiHabitatLocator;
import forestry.apiculture.inventory.ItemInventoryHabitatLocator;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.biome.Biome;
import net.minecraft.client.entity.EntityPlayerSP;
import forestry.api.genetics.AlleleManager;
import forestry.core.utils.Translator;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.Minecraft;
import forestry.apiculture.render.TextureHabitatLocator;
import forestry.api.core.ITextureManager;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import forestry.api.core.Tabs;
import forestry.api.core.ISpriteRegister;
import forestry.core.items.ItemWithGui;

public class ItemHabitatLocator extends ItemWithGui implements ISpriteRegister
{
    private static final String iconName = "forestry:items/biomefinder";
    private final HabitatLocatorLogic locatorLogic;
    
    public ItemHabitatLocator() {
        this.func_77637_a(Tabs.tabApiculture);
        this.func_77625_d(1);
        this.locatorLogic = new HabitatLocatorLogic();
    }
    
    public HabitatLocatorLogic getLocatorLogic() {
        return this.locatorLogic;
    }
    
    public void func_77663_a(final ItemStack p_77663_1_, final World world, final Entity player, final int p_77663_4_, final boolean p_77663_5_) {
        if (!world.field_72995_K) {
            this.locatorLogic.onUpdate(world, player);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerSprites(final ITextureManager manager) {
        final TextureAtlasSprite texture = new TextureHabitatLocator("forestry:items/biomefinder");
        Minecraft.func_71410_x().func_147117_R().setTextureEntry(texture);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack itemstack, @Nullable final World world, final List<String> list, final ITooltipFlag flag) {
        super.func_77624_a(itemstack, world, list, flag);
        final Minecraft minecraft = Minecraft.func_71410_x();
        if (world != null && minecraft.field_71439_g != null) {
            final EntityPlayerSP player = minecraft.field_71439_g;
            final Biome currentBiome = player.field_70170_p.func_180494_b(player.func_180425_c());
            final EnumTemperature temperature = EnumTemperature.getFromBiome(currentBiome, player.func_180425_c());
            final EnumHumidity humidity = EnumHumidity.getFromValue(currentBiome.func_76727_i());
            list.add(Translator.translateToLocal("for.gui.currentBiome") + ": " + currentBiome.func_185359_l());
            list.add(Translator.translateToLocal("for.gui.temperature") + ": " + AlleleManager.climateHelper.toDisplay(temperature));
            list.add(Translator.translateToLocal("for.gui.humidity") + ": " + AlleleManager.climateHelper.toDisplay(humidity));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final ItemStack heldItem, final int data) {
        return new GuiHabitatLocator(player, new ItemInventoryHabitatLocator(player, heldItem));
    }
    
    @Override
    public Container getContainer(final EntityPlayer player, final ItemStack heldItem, final int data) {
        return new ContainerHabitatLocator(player, new ItemInventoryHabitatLocator(player, heldItem));
    }
}
