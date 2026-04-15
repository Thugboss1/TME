// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api;

import net.minecraftforge.fml.common.eventhandler.Cancelable;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import java.util.ArrayList;

public class MultiblockHandler
{
    static ArrayList<IMultiblock> multiblocks;
    
    public static void registerMultiblock(final IMultiblock multiblock) {
        MultiblockHandler.multiblocks.add(multiblock);
    }
    
    public static ArrayList<IMultiblock> getMultiblocks() {
        return MultiblockHandler.multiblocks;
    }
    
    @Deprecated
    public static MultiblockFormEvent postMultiblockFormationEvent(final EntityPlayer player, final IMultiblock multiblock, final BlockPos clickedBlock, final ItemStack hammer) {
        return fireMultiblockFormationEventPre(player, multiblock, clickedBlock, hammer);
    }
    
    public static MultiblockFormEvent fireMultiblockFormationEventPre(final EntityPlayer player, final IMultiblock multiblock, final BlockPos clickedBlock, final ItemStack hammer) {
        final MultiblockFormEvent event = new MultiblockFormEvent.Pre(player, multiblock, clickedBlock, hammer);
        MinecraftForge.EVENT_BUS.post((Event)event);
        return event;
    }
    
    public static MultiblockFormEvent fireMultiblockFormationEventPost(final EntityPlayer player, final IMultiblock multiblock, final BlockPos clickedBlock, final ItemStack hammer) {
        final MultiblockFormEvent event = new MultiblockFormEvent.Post(player, multiblock, clickedBlock, hammer);
        MinecraftForge.EVENT_BUS.post((Event)event);
        return event;
    }
    
    static {
        MultiblockHandler.multiblocks = new ArrayList<IMultiblock>();
    }
    
    public interface IMultiblock
    {
        String getUniqueName();
        
        boolean isBlockTrigger(final IBlockState p0);
        
        boolean createStructure(final World p0, final BlockPos p1, final EnumFacing p2, final EntityPlayer p3);
        
        ItemStack[][][] getStructureManual();
        
        default IBlockState getBlockstateFromStack(final int index, final ItemStack stack) {
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemBlock) {
                return ((ItemBlock)stack.func_77973_b()).func_179223_d().func_176203_a(stack.func_77952_i());
            }
            return null;
        }
        
        IngredientStack[] getTotalMaterials();
        
        @SideOnly(Side.CLIENT)
        boolean overwriteBlockRender(final ItemStack p0, final int p1);
        
        float getManualScale();
        
        @SideOnly(Side.CLIENT)
        boolean canRenderFormedStructure();
        
        @SideOnly(Side.CLIENT)
        void renderFormedStructure();
    }
    
    @Cancelable
    public abstract static class MultiblockFormEvent extends PlayerEvent
    {
        private final IMultiblock multiblock;
        private final BlockPos clickedBlock;
        private final ItemStack hammer;
        
        public MultiblockFormEvent(final EntityPlayer player, final IMultiblock multiblock, final BlockPos clickedBlock, final ItemStack hammer) {
            super(player);
            this.multiblock = multiblock;
            this.clickedBlock = clickedBlock;
            this.hammer = hammer;
        }
        
        public IMultiblock getMultiblock() {
            return this.multiblock;
        }
        
        public BlockPos getClickedBlock() {
            return this.clickedBlock;
        }
        
        public ItemStack getHammer() {
            return this.hammer;
        }
        
        public static class Pre extends MultiblockFormEvent
        {
            public Pre(final EntityPlayer player, final IMultiblock multiblock, final BlockPos clickedBlock, final ItemStack hammer) {
                super(player, multiblock, clickedBlock, hammer);
            }
        }
        
        public static class Post extends MultiblockFormEvent
        {
            public Post(final EntityPlayer player, final IMultiblock multiblock, final BlockPos clickedBlock, final ItemStack hammer) {
                super(player, multiblock, clickedBlock, hammer);
            }
        }
    }
}
