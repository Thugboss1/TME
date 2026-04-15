// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.ranged.item;

import slimeknights.tconstruct.library.client.CustomTextureCreator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.util.text.translation.I18n;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Collection;
import slimeknights.tconstruct.library.Util;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.item.Item;
import slimeknights.tconstruct.tools.TinkerTools;
import net.minecraft.nbt.NBTTagList;
import slimeknights.tconstruct.library.utils.TagUtil;
import java.util.Iterator;
import slimeknights.tconstruct.common.config.Config;
import slimeknights.tconstruct.tools.TinkerMaterials;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.tools.ToolPart;

public class BoltCore extends ToolPart
{
    public static ItemStack GUI_RENDER_ITEMSTACK;
    
    public BoltCore(final int cost) {
        super(cost);
    }
    
    @Override
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            for (final Material mat : TinkerRegistry.getAllMaterials()) {
                if (this.canUseMaterial(mat) && mat.hasStats("shaft")) {
                    subItems.add((Object)getItemstackWithMaterials(mat, TinkerMaterials.iron));
                    if (!Config.listAllToolMaterials) {
                        break;
                    }
                    continue;
                }
            }
        }
    }
    
    @Override
    public Material getMaterial(final ItemStack stack) {
        final NBTTagList materials = TagUtil.getBaseMaterialsTagList(stack);
        return TinkerRegistry.getMaterial(materials.func_150307_f(0));
    }
    
    public static Material getHeadMaterial(final ItemStack stack) {
        final NBTTagList materials = TagUtil.getBaseMaterialsTagList(stack);
        return TinkerRegistry.getMaterial(materials.func_150307_f(1));
    }
    
    @Override
    public ItemStack getItemstackWithMaterial(final Material material) {
        if (material.hasStats("shaft")) {
            return getItemstackWithMaterials(material, Material.UNKNOWN);
        }
        return getItemstackWithMaterials(Material.UNKNOWN, material);
    }
    
    public static ItemStack getItemstackWithMaterials(final Material shaft, final Material head) {
        final ItemStack stack = new ItemStack((Item)TinkerTools.boltCore);
        final NBTTagList tagList = new NBTTagList();
        tagList.func_74742_a((NBTBase)new NBTTagString(shaft.getIdentifier()));
        tagList.func_74742_a((NBTBase)new NBTTagString(head.getIdentifier()));
        final NBTTagCompound rootTag = new NBTTagCompound();
        final NBTTagCompound baseTag = new NBTTagCompound();
        baseTag.func_74782_a("Materials", (NBTBase)tagList);
        rootTag.func_74782_a("TinkerData", (NBTBase)baseTag);
        stack.func_77982_d(rootTag);
        return stack;
    }
    
    public static ItemStack getHeadStack(final ItemStack boltCore) {
        return getItemstackWithMaterials(getHeadMaterial(boltCore), Material.UNKNOWN);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        final Material material = this.getMaterial(stack);
        final Material material2 = getHeadMaterial(stack);
        final boolean shift = Util.isShiftKeyDown();
        if (!this.checkMissingMaterialTooltip(stack, tooltip)) {
            tooltip.addAll(this.getTooltipTraitInfo(material));
            tooltip.addAll(this.getTooltipTraitInfo(material2));
        }
        if (Config.extraTooltips) {
            if (!shift) {
                tooltip.add("");
                tooltip.add(Util.translate("tooltip.tool.holdShift", new Object[0]));
            }
            else {
                tooltip.addAll(this.getTooltipStatsInfo(material));
                tooltip.addAll(this.getTooltipStatsInfo(material2));
            }
        }
        tooltip.addAll(this.getAddedByInfo(material2));
    }
    
    @Nonnull
    @Override
    public String func_77653_i(@Nonnull final ItemStack stack) {
        final Material material = this.getMaterial(stack);
        final Material material2 = getHeadMaterial(stack);
        final String originalItemName = ("" + I18n.func_74838_a(this.func_77657_g(stack) + ".name")).trim();
        final List<Material> materialList = Stream.of(new Material[] { material, material2 }).filter(mat -> mat != Material.UNKNOWN).collect((Collector<? super Material, ?, List<Material>>)Collectors.toList());
        return Material.getCombinedItemName(originalItemName, materialList);
    }
    
    @Override
    public boolean canBeCrafted() {
        return false;
    }
    
    @Override
    public boolean canBeCasted() {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public ItemStack getOutlineRenderStack() {
        if (BoltCore.GUI_RENDER_ITEMSTACK == null) {
            BoltCore.GUI_RENDER_ITEMSTACK = getItemstackWithMaterials(CustomTextureCreator.guiMaterial, CustomTextureCreator.guiMaterial);
        }
        return BoltCore.GUI_RENDER_ITEMSTACK;
    }
    
    @Override
    public boolean canUseMaterialForRendering(final Material mat) {
        return mat.hasStats("head") || this.canUseMaterial(mat);
    }
}
