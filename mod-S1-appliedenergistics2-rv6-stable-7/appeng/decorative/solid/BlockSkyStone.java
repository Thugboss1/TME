// 
// Decompiled by Procyon v0.6.0
// 

package appeng.decorative.solid;

import appeng.core.worlddata.WorldData;
import appeng.util.Platform;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.block.material.Material;
import appeng.block.AEBaseBlock;

public class BlockSkyStone extends AEBaseBlock
{
    private static final float BLOCK_RESISTANCE = 150.0f;
    private static final float BREAK_SPEAK_SCALAR = 0.1f;
    private static final double BREAK_SPEAK_THRESHOLD = 7.0;
    private final SkystoneType type;
    
    public BlockSkyStone(final SkystoneType type) {
        super(Material.field_151576_e);
        this.func_149711_c(50.0f);
        this.field_149781_w = 150.0f;
        if (type == SkystoneType.STONE) {
            this.setHarvestLevel("pickaxe", 3);
        }
        this.type = type;
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void breakFaster(final PlayerEvent.BreakSpeed event) {
        if (event.getState().func_177230_c() == this && event.getEntityPlayer() != null) {
            final ItemStack is = event.getEntityPlayer().func_184582_a(EntityEquipmentSlot.MAINHAND);
            int level = -1;
            if (!is.func_190926_b()) {
                level = is.func_77973_b().getHarvestLevel(is, "pickaxe", event.getEntityPlayer(), event.getState());
            }
            if (this.type != SkystoneType.STONE || level >= 3 || event.getOriginalSpeed() > 7.0) {
                event.setNewSpeed(event.getNewSpeed() / 0.1f);
            }
        }
    }
    
    public void func_176213_c(final World w, final BlockPos pos, final IBlockState state) {
        super.func_176213_c(w, pos, state);
        if (Platform.isServer()) {
            WorldData.instance().compassData().service().updateArea(w, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
    }
    
    public void func_180663_b(final World w, final BlockPos pos, final IBlockState state) {
        super.func_180663_b(w, pos, state);
        if (Platform.isServer()) {
            WorldData.instance().compassData().service().updateArea(w, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
    }
    
    public enum SkystoneType
    {
        STONE, 
        BLOCK, 
        BRICK, 
        SMALL_BRICK;
    }
}
