// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types;

import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("ellipsoid")
public class RitualEllipsoid extends Ritual
{
    public static final String SPHEROID_RANGE = "spheroidRange";
    public static final String CHEST_RANGE = "chest";
    private boolean cached;
    private BlockPos currentPos;
    
    public RitualEllipsoid() {
        super("ritualEllipsoid", 0, 20000, "ritual.bloodmagic.ellipseRitual");
        this.cached = false;
        this.addBlockRange("spheroidRange", new AreaDescriptor.Rectangle(new BlockPos(-10, -10, -10), new BlockPos(11, 11, 11)));
        this.addBlockRange("chest", new AreaDescriptor.Rectangle(new BlockPos(0, 1, 0), 1));
        this.setMaximumVolumeAndDistanceOfRange("spheroidRange", 0, 32, 32);
        this.setMaximumVolumeAndDistanceOfRange("chest", 1, 3, 3);
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final World world = masterRitualStone.getWorldObj();
        final int currentEssence = masterRitualStone.getOwnerNetwork().getCurrentEssence();
        final BlockPos masterPos = masterRitualStone.getBlockPos();
        final AreaDescriptor chestRange = masterRitualStone.getBlockRange("chest");
        final TileEntity tileInventory = world.func_175625_s((BlockPos)chestRange.getContainedPositions(masterPos).get(0));
        if (currentEssence < this.getRefreshCost()) {
            masterRitualStone.getOwnerNetwork().causeNausea();
            return;
        }
        final AreaDescriptor sphereRange = masterRitualStone.getBlockRange("spheroidRange");
        final AxisAlignedBB sphereBB = sphereRange.getAABB(masterPos);
        final int minX = (int)(masterPos.func_177958_n() - sphereBB.field_72340_a);
        final int maxX = (int)(sphereBB.field_72336_d - masterPos.func_177958_n()) - 1;
        final int minY = (int)(masterPos.func_177956_o() - sphereBB.field_72338_b);
        final int maxY = (int)(sphereBB.field_72337_e - masterPos.func_177956_o()) - 1;
        final int minZ = (int)(masterPos.func_177952_p() - sphereBB.field_72339_c);
        final int maxZ = (int)(sphereBB.field_72334_f - masterPos.func_177952_p()) - 1;
        if (tileInventory == null || !tileInventory.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, EnumFacing.DOWN)) {
            return;
        }
        final IItemHandler itemHandler = (IItemHandler)tileInventory.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, EnumFacing.DOWN);
        if (itemHandler.getSlots() <= 0) {
            return;
        }
        int blockSlot = -1;
        for (int invSlot = 0; invSlot < itemHandler.getSlots(); ++invSlot) {
            final ItemStack stack = itemHandler.extractItem(invSlot, 1, true);
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemBlock) {
                blockSlot = invSlot;
                break;
            }
        }
        if (blockSlot == -1) {
            return;
        }
        final int xR = Math.max(maxX, minX);
        final int yR = Math.max(maxY, minY);
        final int zR = Math.max(maxZ, minZ);
        int j = -minX;
        int i = -minY;
        int k = -minZ;
        if (this.currentPos != null) {
            j = this.currentPos.func_177956_o();
            i = Math.min(xR, Math.max(-minX, this.currentPos.func_177958_n()));
            k = Math.min(zR, Math.max(-minZ, this.currentPos.func_177952_p()));
        }
        int checks = 0;
        final int maxChecks = 100;
        if (j <= maxY) {
            while (i <= maxX) {
                while (k <= maxZ) {
                    if (++checks >= maxChecks) {
                        this.currentPos = new BlockPos(i, j, k);
                        return;
                    }
                    if (this.checkIfEllipsoidShell(xR, yR, zR, i, j, k)) {
                        final BlockPos newPos = masterPos.func_177982_a(i, j, k);
                        if (world.func_180495_p(newPos).func_177230_c().func_176200_f((IBlockAccess)world, newPos)) {
                            final IBlockState placeState = Block.func_149634_a(itemHandler.getStackInSlot(blockSlot).func_77973_b()).func_176203_a(itemHandler.getStackInSlot(blockSlot).func_77952_i());
                            world.func_175656_a(newPos, placeState);
                            itemHandler.extractItem(blockSlot, 1, false);
                            tileInventory.func_70296_d();
                            masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(this.getRefreshCost()));
                            ++k;
                            this.currentPos = new BlockPos(i, j, k);
                            return;
                        }
                        ++k;
                    }
                    else {
                        ++k;
                    }
                }
                ++i;
                k = -minZ;
            }
            ++j;
            i = -minX;
            this.currentPos = new BlockPos(i, j, k);
            return;
        }
        j = -minY;
        this.currentPos = new BlockPos(i, j, k);
    }
    
    public boolean checkIfEllipsoidShell(final int xR, final int yR, final int zR, final int xOff, final int yOff, final int zOff) {
        return this.checkIfEllipsoid((float)xR, (float)yR, (float)zR, (float)xOff, (float)yOff, (float)zOff) && (!this.checkIfEllipsoid((float)xR, (float)yR, (float)zR, (float)(xOff + 1), (float)yOff, (float)zOff) || !this.checkIfEllipsoid((float)xR, (float)yR, (float)zR, (float)(xOff - 1), (float)yOff, (float)zOff) || !this.checkIfEllipsoid((float)xR, (float)yR, (float)zR, (float)xOff, (float)(yOff + 1), (float)zOff) || !this.checkIfEllipsoid((float)xR, (float)yR, (float)zR, (float)xOff, (float)(yOff - 1), (float)zOff) || !this.checkIfEllipsoid((float)xR, (float)yR, (float)zR, (float)xOff, (float)yOff, (float)(zOff + 1)) || !this.checkIfEllipsoid((float)xR, (float)yR, (float)zR, (float)xOff, (float)yOff, (float)(zOff - 1)));
    }
    
    public boolean checkIfEllipsoid(final float xR, final float yR, final float zR, final float xOff, final float yOff, final float zOff) {
        final float possOffset = 0.5f;
        return xOff * xOff / ((xR + possOffset) * (xR + possOffset)) + yOff * yOff / ((yR + possOffset) * (yR + possOffset)) + zOff * zOff / ((zR + possOffset) * (zR + possOffset)) <= 1.0f;
    }
    
    @Override
    public int getRefreshCost() {
        return 5;
    }
    
    @Override
    public int getRefreshTime() {
        return 1;
    }
    
    @Override
    public void gatherComponents(final Consumer<RitualComponent> components) {
        this.addCornerRunes(components, 1, 0, EnumRuneType.DUSK);
        this.addRune(components, 4, 0, 0, EnumRuneType.FIRE);
        this.addRune(components, 5, 0, 0, EnumRuneType.FIRE);
        this.addRune(components, 5, 0, -1, EnumRuneType.FIRE);
        this.addRune(components, 5, 0, -2, EnumRuneType.FIRE);
        this.addRune(components, -4, 0, 0, EnumRuneType.FIRE);
        this.addRune(components, -5, 0, 0, EnumRuneType.FIRE);
        this.addRune(components, -5, 0, 1, EnumRuneType.FIRE);
        this.addRune(components, -5, 0, 2, EnumRuneType.FIRE);
        this.addRune(components, 0, 0, 4, EnumRuneType.AIR);
        this.addRune(components, 0, 0, 5, EnumRuneType.AIR);
        this.addRune(components, 1, 0, 5, EnumRuneType.AIR);
        this.addRune(components, 2, 0, 5, EnumRuneType.AIR);
        this.addRune(components, 0, 0, -4, EnumRuneType.AIR);
        this.addRune(components, 0, 0, -5, EnumRuneType.AIR);
        this.addRune(components, -1, 0, -5, EnumRuneType.AIR);
        this.addRune(components, -2, 0, -5, EnumRuneType.AIR);
        this.addRune(components, 3, 0, 1, EnumRuneType.EARTH);
        this.addRune(components, 3, 0, 2, EnumRuneType.EARTH);
        this.addRune(components, 3, 0, 3, EnumRuneType.EARTH);
        this.addRune(components, 2, 0, 3, EnumRuneType.EARTH);
        this.addRune(components, -3, 0, -1, EnumRuneType.EARTH);
        this.addRune(components, -3, 0, -2, EnumRuneType.EARTH);
        this.addRune(components, -3, 0, -3, EnumRuneType.EARTH);
        this.addRune(components, -2, 0, -3, EnumRuneType.EARTH);
        this.addRune(components, 1, 0, -3, EnumRuneType.WATER);
        this.addRune(components, 2, 0, -3, EnumRuneType.WATER);
        this.addRune(components, 3, 0, -3, EnumRuneType.WATER);
        this.addRune(components, 3, 0, -2, EnumRuneType.WATER);
        this.addRune(components, -1, 0, 3, EnumRuneType.WATER);
        this.addRune(components, -2, 0, 3, EnumRuneType.WATER);
        this.addRune(components, -3, 0, 3, EnumRuneType.WATER);
        this.addRune(components, -3, 0, 2, EnumRuneType.WATER);
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualEllipsoid();
    }
}
