// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types;

import net.minecraft.init.Blocks;
import WayofTime.bloodmagic.altar.ComponentType;
import net.minecraft.block.Block;
import WayofTime.bloodmagic.block.BlockBloodRune;
import net.minecraft.item.ItemBlock;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.EntityLightningBolt;
import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import WayofTime.bloodmagic.util.BlockStack;
import WayofTime.bloodmagic.util.Utils;
import net.minecraft.util.math.Vec3i;
import net.minecraft.item.Item;
import WayofTime.bloodmagic.core.RegistrarBloodMagicBlocks;
import net.minecraft.world.IBlockAccess;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import java.util.Collection;
import java.util.ArrayList;
import WayofTime.bloodmagic.altar.AltarTier;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.altar.AltarComponent;
import java.util.Iterator;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("altar_builder")
public class RitualAltarBuilder extends Ritual
{
    private Iterator<AltarComponent> altarComponentsIterator;
    private boolean cycleDone;
    private AltarComponent currentComponent;
    private BlockPos currentPos;
    
    public RitualAltarBuilder() {
        super("ritualAltarBuilder", 0, 450, "ritual.bloodmagic.altarBuilderRitual");
        this.altarComponentsIterator = new ArrayList<AltarComponent>(AltarTier.values()[AltarTier.MAXTIERS - 1].getAltarComponents()).iterator();
        this.cycleDone = false;
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final World world = masterRitualStone.getWorldObj();
        final TileEntity tileEntity = world.func_175625_s(masterRitualStone.getBlockPos().func_177984_a());
        final BlockPos altarPos = masterRitualStone.getBlockPos().func_177981_b(2);
        final int currentEssence = masterRitualStone.getOwnerNetwork().getCurrentEssence();
        if (currentEssence < this.getRefreshCost()) {
            masterRitualStone.getOwnerNetwork().causeNausea();
            return;
        }
        if (this.cycleDone) {
            this.altarComponentsIterator = new ArrayList<AltarComponent>(AltarTier.values()[AltarTier.MAXTIERS - 1].getAltarComponents()).iterator();
        }
        if (world.func_180495_p(altarPos).func_177230_c().func_176200_f((IBlockAccess)world, altarPos) && this.hasItem(tileEntity, Item.func_150898_a(RegistrarBloodMagicBlocks.ALTAR), 0, true)) {
            world.func_175656_a(altarPos, RegistrarBloodMagicBlocks.ALTAR.func_176223_P());
            this.lightning(world, altarPos);
            masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(this.getRefreshCost()));
        }
        if (this.altarComponentsIterator.hasNext()) {
            this.currentComponent = this.altarComponentsIterator.next();
            this.currentPos = altarPos.func_177971_a((Vec3i)this.currentComponent.getOffset());
            if (world.func_180495_p(this.currentPos).func_177230_c().func_176200_f((IBlockAccess)world, this.currentPos)) {
                switch (this.currentComponent.getComponent()) {
                    case NOTAIR: {
                        final BlockStack blockStack = this.getMundaneBlock(tileEntity);
                        if (blockStack != null) {
                            world.func_180501_a(this.currentPos, blockStack.getState(), 3);
                            this.lightning(world, this.currentPos);
                            masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(this.getRefreshCost()));
                            break;
                        }
                        break;
                    }
                    case BLOODRUNE: {
                        final BlockStack blockStack = this.getBloodRune(tileEntity);
                        if (blockStack != null) {
                            world.func_180501_a(this.currentPos, blockStack.getState(), 3);
                            this.lightning(world, this.currentPos);
                            masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(this.getRefreshCost()));
                            break;
                        }
                        break;
                    }
                    default: {
                        final BlockStack blockStack = new BlockStack(Utils.getBlockForComponent(this.currentComponent.getComponent()), 0);
                        if (this.hasItem(tileEntity, Item.func_150898_a(blockStack.getBlock()), blockStack.getMeta(), true)) {
                            world.func_180501_a(this.currentPos, blockStack.getState(), 3);
                            this.lightning(world, this.currentPos);
                            masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(this.getRefreshCost()));
                            break;
                        }
                        break;
                    }
                }
            }
        }
        else {
            this.cycleDone = true;
        }
    }
    
    @Override
    public int getRefreshCost() {
        return 75;
    }
    
    @Override
    public int getRefreshTime() {
        return 12;
    }
    
    @Override
    public void gatherComponents(final Consumer<RitualComponent> components) {
        for (int i = -12; i <= -8; ++i) {
            this.addRune(components, i, -6, 13, EnumRuneType.AIR);
            this.addRune(components, i, -6, -13, EnumRuneType.FIRE);
            this.addRune(components, 13, -6, i, EnumRuneType.EARTH);
            this.addRune(components, -13, -6, i, EnumRuneType.WATER);
            this.addRune(components, i, 5, 13, EnumRuneType.AIR);
            this.addRune(components, i, 5, -13, EnumRuneType.FIRE);
            this.addRune(components, 13, 5, i, EnumRuneType.EARTH);
            this.addRune(components, -13, 5, i, EnumRuneType.WATER);
        }
        for (int i = 8; i <= 12; ++i) {
            this.addRune(components, i, -6, 13, EnumRuneType.AIR);
            this.addRune(components, i, -6, -13, EnumRuneType.FIRE);
            this.addRune(components, 13, -6, i, EnumRuneType.EARTH);
            this.addRune(components, -13, -6, i, EnumRuneType.WATER);
            this.addRune(components, i, 5, 13, EnumRuneType.AIR);
            this.addRune(components, i, 5, -13, EnumRuneType.FIRE);
            this.addRune(components, 13, 5, i, EnumRuneType.EARTH);
            this.addRune(components, -13, 5, i, EnumRuneType.WATER);
        }
        for (int i = -6; i <= -4; ++i) {
            this.addCornerRunes(components, 13, i, EnumRuneType.DUSK);
        }
        for (int i = 3; i <= 5; ++i) {
            this.addCornerRunes(components, 13, i, EnumRuneType.DUSK);
        }
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualAltarBuilder();
    }
    
    public void lightning(final World world, final BlockPos blockPos) {
        world.func_72942_c((Entity)new EntityLightningBolt(world, (double)blockPos.func_177958_n(), (double)blockPos.func_177956_o(), (double)blockPos.func_177952_p(), true));
    }
    
    public boolean hasItem(final TileEntity tileEntity, final Item item, final int damage, final boolean consumeItem) {
        if (tileEntity != null) {
            if (tileEntity.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, EnumFacing.DOWN)) {
                final IItemHandler itemHandler = (IItemHandler)tileEntity.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, EnumFacing.DOWN);
                if (itemHandler.getSlots() <= 0) {
                    return false;
                }
                for (int i = 0; i < itemHandler.getSlots(); ++i) {
                    if (!itemHandler.getStackInSlot(i).func_190926_b() && itemHandler.getStackInSlot(i).func_77973_b() == item && itemHandler.getStackInSlot(i).func_77952_i() == damage && !itemHandler.extractItem(i, 1, !consumeItem).func_190926_b()) {
                        return true;
                    }
                }
            }
            else if (tileEntity instanceof IInventory) {
                final IInventory inv = (IInventory)tileEntity;
                for (int i = 0; i < inv.func_70302_i_(); ++i) {
                    if (!inv.func_70301_a(0).func_190926_b() && inv.func_70301_a(i).func_77973_b() == item && inv.func_70301_a(i).func_77952_i() == damage) {
                        if (consumeItem) {
                            inv.func_70298_a(i, 1);
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    public BlockStack getBloodRune(final TileEntity tileEntity) {
        if (tileEntity != null) {
            if (tileEntity.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, EnumFacing.DOWN)) {
                final IItemHandler itemHandler = (IItemHandler)tileEntity.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, EnumFacing.DOWN);
                if (itemHandler.getSlots() <= 0) {
                    return null;
                }
                for (int i = 0; i < itemHandler.getSlots(); ++i) {
                    if (!itemHandler.getStackInSlot(i).func_190926_b() && itemHandler.getStackInSlot(i).func_77973_b() instanceof ItemBlock && Block.func_149634_a(itemHandler.getStackInSlot(i).func_77973_b()) instanceof BlockBloodRune && itemHandler.extractItem(i, 1, true) != null) {
                        final BlockStack blockStack = new BlockStack(Utils.getBlockForComponent(ComponentType.BLOODRUNE), itemHandler.getStackInSlot(i).func_77952_i());
                        itemHandler.extractItem(i, 1, false);
                        return blockStack;
                    }
                }
            }
            else if (tileEntity instanceof IInventory) {
                final IInventory inv = (IInventory)tileEntity;
                for (int i = 0; i < inv.func_70302_i_(); ++i) {
                    if (!inv.func_70301_a(i).func_190926_b() && inv.func_70301_a(i).func_77973_b() instanceof ItemBlock && Block.func_149634_a(inv.func_70301_a(i).func_77973_b()) instanceof BlockBloodRune) {
                        final BlockStack blockStack = new BlockStack(Utils.getBlockForComponent(ComponentType.BLOODRUNE), inv.func_70301_a(i).func_77952_i());
                        inv.func_70298_a(i, 1);
                        return blockStack;
                    }
                }
            }
        }
        return null;
    }
    
    public BlockStack getMundaneBlock(final TileEntity tileEntity) {
        if (tileEntity != null) {
            if (tileEntity.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, EnumFacing.DOWN)) {
                final IItemHandler itemHandler = (IItemHandler)tileEntity.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, EnumFacing.DOWN);
                if (itemHandler.getSlots() <= 0) {
                    return null;
                }
                for (int i = 0; i < itemHandler.getSlots(); ++i) {
                    if (!itemHandler.getStackInSlot(i).func_190926_b() && itemHandler.getStackInSlot(i).func_77973_b() instanceof ItemBlock && !(Block.func_149634_a(itemHandler.getStackInSlot(i).func_77973_b()) instanceof BlockBloodRune) && !itemHandler.extractItem(i, 1, true).func_190926_b()) {
                        final Block block = Block.func_149634_a(itemHandler.getStackInSlot(i).func_77973_b());
                        if (block != Blocks.field_150350_a && block != Blocks.field_150426_aN && block != RegistrarBloodMagicBlocks.DECORATIVE_BRICK) {
                            final BlockStack blockStack = new BlockStack(block, itemHandler.getStackInSlot(i).func_77952_i());
                            itemHandler.extractItem(i, 1, false);
                            return blockStack;
                        }
                    }
                }
            }
            else if (tileEntity instanceof IInventory) {
                final IInventory inv = (IInventory)tileEntity;
                for (int i = 0; i < inv.func_70302_i_(); ++i) {
                    if (!inv.func_70301_a(i).func_190926_b() && inv.func_70301_a(i).func_77973_b() instanceof ItemBlock && !(Block.func_149634_a(inv.func_70301_a(i).func_77973_b()) instanceof BlockBloodRune)) {
                        final Block block = Block.func_149634_a(inv.func_70301_a(i).func_77973_b());
                        if (block != Blocks.field_150426_aN && block != RegistrarBloodMagicBlocks.DECORATIVE_BRICK) {
                            final BlockStack blockStack = new BlockStack(block, inv.func_70301_a(i).func_77952_i());
                            inv.func_70298_a(i, 1);
                            return blockStack;
                        }
                    }
                }
            }
        }
        return null;
    }
}
