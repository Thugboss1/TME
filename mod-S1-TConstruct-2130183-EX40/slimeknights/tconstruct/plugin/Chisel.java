// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.plugin;

import net.minecraftforge.fml.common.event.FMLInterModComms;
import net.minecraft.nbt.NBTBase;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import com.google.common.eventbus.Subscribe;
import slimeknights.tconstruct.gadgets.TinkerGadgets;
import slimeknights.tconstruct.gadgets.block.BlockBrownstone;
import net.minecraft.block.Block;
import slimeknights.tconstruct.smeltery.TinkerSmeltery;
import slimeknights.tconstruct.smeltery.block.BlockSeared;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import slimeknights.mantle.pulsar.pulse.Pulse;

@Pulse(id = "chiselIntegration", modsRequired = "chisel", defaultEnable = true)
public class Chisel
{
    public static final String modid = "chisel";
    public static final String PulseId = "chiselIntegration";
    
    @Subscribe
    public void init(final FMLInitializationEvent event) {
        for (final BlockSeared.SearedType type : BlockSeared.SearedType.values()) {
            if (type != BlockSeared.SearedType.COBBLE) {
                this.addChiselVariation((Block)TinkerSmeltery.searedBlock, type.getMeta(), "seared_block");
            }
        }
        for (final BlockBrownstone.BrownstoneType type2 : BlockBrownstone.BrownstoneType.values()) {
            if (type2 != BlockBrownstone.BrownstoneType.ROUGH) {
                this.addChiselVariation((Block)TinkerGadgets.brownstone, type2.getMeta(), "brownstone_tconstruct");
            }
        }
    }
    
    protected void addChiselVariation(final Block block, final int meta, final String groupName) {
        if (block != null) {
            final NBTTagCompound nbt = new NBTTagCompound();
            nbt.func_74778_a("group", groupName);
            nbt.func_74782_a("stack", (NBTBase)new ItemStack(block, 1, meta).func_77955_b(new NBTTagCompound()));
            nbt.func_74778_a("block", block.getRegistryName().toString());
            nbt.func_74768_a("meta", meta);
            FMLInterModComms.sendMessage("chisel", "add_variation", nbt);
        }
    }
}
