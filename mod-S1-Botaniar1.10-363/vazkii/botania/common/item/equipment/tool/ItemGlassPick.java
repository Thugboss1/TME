// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.tool;

import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.init.Blocks;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.item.Item;
import vazkii.botania.common.item.equipment.tool.manasteel.ItemManasteelPick;

public class ItemGlassPick extends ItemManasteelPick
{
    private static final int MANA_PER_DAMAGE = 160;
    private static final Item.ToolMaterial MATERIAL;
    
    public ItemGlassPick() {
        super(ItemGlassPick.MATERIAL, "glassPick");
        MinecraftForge.EVENT_BUS.register((Object)this);
        this.field_185065_c = -1.0f;
    }
    
    @SubscribeEvent
    public void onBlockDrops(final BlockEvent.HarvestDropsEvent event) {
        if (event.getHarvester() != null && event.getState() != null && event.getDrops() != null && event.getDrops().isEmpty() && !event.getHarvester().func_184614_ca().func_190926_b() && event.getHarvester().func_184614_ca().func_77973_b() == this && event.getState().func_185904_a() == Material.field_151592_s && event.getState().func_177230_c().canSilkHarvest(event.getWorld(), event.getPos(), event.getState(), event.getHarvester())) {
            event.getDrops().add(new ItemStack(event.getState().func_177230_c(), 1, event.getState().func_177230_c().func_176201_c(event.getState())));
        }
    }
    
    @Override
    public int getManaPerDmg() {
        return 160;
    }
    
    @Override
    public boolean func_82789_a(final ItemStack par1ItemStack, @Nonnull final ItemStack par2ItemStack) {
        return par2ItemStack.func_77973_b() == Item.func_150898_a(Blocks.field_150359_w) || super.func_82789_a(par1ItemStack, par2ItemStack);
    }
    
    @Override
    public int getSortingPriority(final ItemStack stack) {
        return 0;
    }
    
    static {
        MATERIAL = EnumHelper.addToolMaterial("MANASTEEL_GLASS", 0, 125, 4.8f, 0.0f, 10);
    }
}
