// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item;

import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import java.lang.reflect.AnnotatedElement;
import ic2.core.profile.Version;
import ic2.core.init.Localization;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import ic2.core.init.BlocksItems;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.creativetab.CreativeTabs;
import ic2.core.IC2;
import net.minecraft.block.Block;
import java.util.HashSet;
import ic2.core.item.tool.HarvestLevel;
import ic2.core.ref.ItemName;
import ic2.core.item.tool.ToolClass;
import java.util.Set;
import ic2.api.item.IBoxable;
import ic2.core.ref.IItemModelProvider;
import net.minecraft.item.ItemTool;

public abstract class ItemToolIC2 extends ItemTool implements IItemModelProvider, IBoxable
{
    private final Set<ToolClass> toolClasses;
    
    protected ItemToolIC2(final ItemName name, final HarvestLevel harvestLevel, final Set<ToolClass> toolClasses) {
        this(name, harvestLevel, toolClasses, new HashSet<Block>());
    }
    
    protected ItemToolIC2(final ItemName name, final HarvestLevel harvestLevel, final Set<ToolClass> toolClasses, final Set<Block> mineableBlocks) {
        this(name, 0.0f, 0.0f, harvestLevel, toolClasses, mineableBlocks);
    }
    
    protected ItemToolIC2(final ItemName name, final float damage, final float speed, final HarvestLevel harvestLevel, final Set<ToolClass> toolClasses, final Set<Block> mineableBlocks) {
        super(damage, speed, harvestLevel.toolMaterial, (Set)mineableBlocks);
        this.toolClasses = toolClasses;
        this.func_77625_d(1);
        this.func_77637_a((CreativeTabs)IC2.tabIC2);
        for (final ToolClass toolClass : toolClasses) {
            if (toolClass.name != null) {
                this.setHarvestLevel(toolClass.name, harvestLevel.level);
            }
        }
        if (toolClasses.contains(ToolClass.Pickaxe) && harvestLevel.toolMaterial == Item.ToolMaterial.DIAMOND) {
            mineableBlocks.add(Blocks.field_150343_Z);
            mineableBlocks.add(Blocks.field_150450_ax);
            mineableBlocks.add(Blocks.field_150439_ay);
        }
        if (name != null) {
            this.func_77655_b(name.name());
            BlocksItems.registerItem(this, IC2.getIdentifier(name.name()));
            name.setInstance(this);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels(final ItemName name) {
        ItemIC2.registerModel((Item)this, 0, name, null);
    }
    
    public String func_77658_a() {
        return "ic2." + super.func_77658_a().substring(5);
    }
    
    public String func_77667_c(final ItemStack itemStack) {
        return this.func_77658_a();
    }
    
    public String func_77657_g(final ItemStack itemStack) {
        return this.func_77667_c(itemStack);
    }
    
    public String func_77653_i(final ItemStack itemStack) {
        return Localization.translate(this.func_77667_c(itemStack));
    }
    
    protected boolean func_194125_a(final CreativeTabs tab) {
        return this.isEnabled() && super.func_194125_a(tab);
    }
    
    protected boolean isEnabled() {
        return Version.shouldEnable(this.getClass());
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        return ItemIC2.shouldReequip(oldStack, newStack, slotChanged);
    }
    
    public boolean canHarvestBlock(final IBlockState state, final ItemStack itemStack) {
        final Material material = state.func_185904_a();
        for (final ToolClass toolClass : this.toolClasses) {
            if (toolClass.whitelist.contains(state.func_177230_c()) || toolClass.whitelist.contains(material)) {
                return true;
            }
        }
        return super.canHarvestBlock(state, itemStack);
    }
    
    public float func_150893_a(final ItemStack itemStack, final IBlockState state) {
        if (this.canHarvestBlock(state, itemStack)) {
            return this.field_77864_a;
        }
        return super.func_150893_a(itemStack, state);
    }
    
    public boolean canBeStoredInToolbox(final ItemStack itemStack) {
        return true;
    }
}
