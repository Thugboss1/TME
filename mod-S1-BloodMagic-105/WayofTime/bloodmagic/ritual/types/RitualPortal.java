// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types;

import net.minecraft.nbt.NBTBase;
import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import WayofTime.bloodmagic.tile.TileDimensionalPortal;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import WayofTime.bloodmagic.teleport.PortalLocation;
import WayofTime.bloodmagic.ritual.portal.LocationsHandler;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import WayofTime.bloodmagic.core.RegistrarBloodMagicBlocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("portal")
public class RitualPortal extends Ritual
{
    public static final String PORTAL_NBT_TAG = "PortalRitualTag";
    public static final String PORTAL_ID_TAG = "PortalRitualID";
    private NBTTagCompound portalRitualTag;
    
    public RitualPortal() {
        super("ritualPortal", 0, 50000, "ritual.bloodmagic.portalRitual");
        this.portalRitualTag = new NBTTagCompound();
    }
    
    @Override
    public boolean activateRitual(final IMasterRitualStone masterRitualStone, final EntityPlayer player, final UUID owner) {
        final World world = masterRitualStone.getWorldObj();
        final int x = masterRitualStone.getBlockPos().func_177958_n();
        final int y = masterRitualStone.getBlockPos().func_177956_o();
        final int z = masterRitualStone.getBlockPos().func_177952_p();
        final EnumFacing direction = masterRitualStone.getDirection();
        String name = owner.toString();
        if (!world.field_72995_K) {
            this.portalRitualTag.func_82580_o("PortalRitualID");
            if (direction == EnumFacing.NORTH || direction == EnumFacing.SOUTH) {
                for (int i = x - 3; i <= x + 3; ++i) {
                    for (int k = z - 2; k <= z + 2; ++k) {
                        if (!world.func_175623_d(new BlockPos(i, y, k)) && this.getBlockState(world, i, y, k).func_177230_c() != RegistrarBloodMagicBlocks.RITUAL_STONE) {
                            final IBlockState blockState = this.getBlockState(world, i, y, k);
                            name = this.addStringToEnd(name, ForgeRegistries.BLOCKS.getKey((IForgeRegistryEntry)blockState.func_177230_c()) + String.valueOf(blockState.func_177230_c().func_176201_c(blockState)));
                        }
                    }
                }
                for (int j = y + 1; j <= y + 5; ++j) {
                    if (!world.func_175623_d(new BlockPos(x - 3, j, z)) && this.getBlockState(world, x - 3, j, z).func_177230_c() != RegistrarBloodMagicBlocks.RITUAL_STONE) {
                        final IBlockState blockState = this.getBlockState(world, x - 3, j, z);
                        name = this.addStringToEnd(name, ForgeRegistries.BLOCKS.getKey((IForgeRegistryEntry)blockState.func_177230_c()) + String.valueOf(blockState.func_177230_c().func_176201_c(blockState)));
                    }
                }
                for (int j = y + 1; j <= y + 5; ++j) {
                    if (!world.func_175623_d(new BlockPos(x + 3, j, z)) && this.getBlockState(world, x + 3, j, z) != RegistrarBloodMagicBlocks.RITUAL_STONE) {
                        final IBlockState blockState = this.getBlockState(world, x + 3, j, z);
                        name = this.addStringToEnd(name, ForgeRegistries.BLOCKS.getKey((IForgeRegistryEntry)blockState.func_177230_c()) + String.valueOf(blockState.func_177230_c().func_176201_c(blockState)));
                    }
                }
            }
            else if (direction == EnumFacing.EAST || direction == EnumFacing.WEST) {
                for (int l = z - 3; l <= z + 3; ++l) {
                    for (int m = x - 2; m <= x + 2; ++m) {
                        if (!world.func_175623_d(new BlockPos(m, y, l)) && this.getBlockState(world, m, y, l).func_177230_c() != RegistrarBloodMagicBlocks.RITUAL_STONE) {
                            final IBlockState blockState = this.getBlockState(world, m, y, l);
                            name = this.addStringToEnd(name, ForgeRegistries.BLOCKS.getKey((IForgeRegistryEntry)blockState.func_177230_c()) + String.valueOf(blockState.func_177230_c().func_176201_c(blockState)));
                        }
                    }
                }
                for (int j = y + 1; j <= y + 5; ++j) {
                    if (!world.func_175623_d(new BlockPos(x, j, z - 3)) && this.getBlockState(world, x, j, z - 3).func_177230_c() != RegistrarBloodMagicBlocks.RITUAL_STONE) {
                        final IBlockState blockState = this.getBlockState(world, x, j, z - 3);
                        name = this.addStringToEnd(name, ForgeRegistries.BLOCKS.getKey((IForgeRegistryEntry)blockState.func_177230_c()) + String.valueOf(blockState.func_177230_c().func_176201_c(blockState)));
                    }
                }
                for (int j = y + 1; j <= y + 5; ++j) {
                    if (!world.func_175623_d(new BlockPos(x, j, z + 3)) && this.getBlockState(world, x, j, z + 3).func_177230_c() != RegistrarBloodMagicBlocks.RITUAL_STONE) {
                        final IBlockState blockState = this.getBlockState(world, x, j, z + 3);
                        name = this.addStringToEnd(name, ForgeRegistries.BLOCKS.getKey((IForgeRegistryEntry)blockState.func_177230_c()) + String.valueOf(blockState.func_177230_c().func_176201_c(blockState)));
                    }
                }
            }
            if (LocationsHandler.getLocationsHandler().addLocation(name, new PortalLocation(x, y + 1, z, world.field_73011_w.getDimension()))) {
                this.portalRitualTag.func_74778_a("PortalRitualID", name);
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final World world = masterRitualStone.getWorldObj();
        if (world.field_72995_K) {
            return;
        }
        final int x = masterRitualStone.getBlockPos().func_177958_n();
        final int y = masterRitualStone.getBlockPos().func_177956_o();
        final int z = masterRitualStone.getBlockPos().func_177952_p();
        final EnumFacing direction = masterRitualStone.getDirection();
        if (direction == EnumFacing.NORTH || direction == EnumFacing.SOUTH) {
            for (int i = x - 1; i <= x + 1; ++i) {
                for (int j = y + 1; j <= y + 3; ++j) {
                    final BlockPos tempPos = new BlockPos(i, j, z);
                    if (world.func_175623_d(tempPos)) {
                        final IBlockState blockState = RegistrarBloodMagicBlocks.DIMENSIONAL_PORTAL.func_176203_a(0);
                        world.func_180501_a(tempPos, blockState, 3);
                        if (world.func_175625_s(tempPos) != null && world.func_175625_s(tempPos) instanceof TileDimensionalPortal) {
                            final TileDimensionalPortal tile = (TileDimensionalPortal)world.func_175625_s(tempPos);
                            tile.setMasterStonePos(masterRitualStone.getBlockPos());
                            tile.portalID = this.portalRitualTag.func_74779_i("PortalRitualID");
                        }
                    }
                }
            }
        }
        else if (direction == EnumFacing.EAST || direction == EnumFacing.WEST) {
            for (int k = z - 1; k <= z + 1; ++k) {
                for (int j = y + 1; j <= y + 3; ++j) {
                    final BlockPos tempPos = new BlockPos(x, j, k);
                    if (world.func_175623_d(tempPos)) {
                        final IBlockState blockState = RegistrarBloodMagicBlocks.DIMENSIONAL_PORTAL.func_176203_a(1);
                        world.func_180501_a(tempPos, blockState, 3);
                        if (world.func_175625_s(tempPos) != null && world.func_175625_s(tempPos) instanceof TileDimensionalPortal) {
                            final TileDimensionalPortal tile = (TileDimensionalPortal)world.func_175625_s(tempPos);
                            tile.setMasterStonePos(masterRitualStone.getBlockPos());
                            tile.portalID = this.portalRitualTag.func_74779_i("PortalRitualID");
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public void stopRitual(final IMasterRitualStone masterRitualStone, final BreakType breakType) {
        final World world = masterRitualStone.getWorldObj();
        final int x = masterRitualStone.getBlockPos().func_177958_n();
        final int y = masterRitualStone.getBlockPos().func_177956_o();
        final int z = masterRitualStone.getBlockPos().func_177952_p();
        final EnumFacing direction = masterRitualStone.getDirection();
        LocationsHandler.getLocationsHandler().removeLocation(this.portalRitualTag.func_74779_i("PortalRitualID"), new PortalLocation(x, y + 1, z, world.field_73011_w.getDimension()));
        if (direction == EnumFacing.NORTH || direction == EnumFacing.SOUTH) {
            for (int i = x - 2; i <= x + 2; ++i) {
                for (int j = y + 1; j <= y + 3; ++j) {
                    if (this.getBlockState(world, i, j, z).func_177230_c() == RegistrarBloodMagicBlocks.DIMENSIONAL_PORTAL) {
                        world.func_175698_g(new BlockPos(i, j, z));
                    }
                }
            }
        }
        else if (direction == EnumFacing.EAST || direction == EnumFacing.WEST) {
            for (int k = z - 2; k <= z + 2; ++k) {
                for (int j = y + 1; j <= y + 3; ++j) {
                    if (this.getBlockState(world, x, j, k).func_177230_c() == RegistrarBloodMagicBlocks.DIMENSIONAL_PORTAL) {
                        world.func_175698_g(new BlockPos(x, j, k));
                    }
                }
            }
        }
        this.portalRitualTag.func_82580_o("PortalRitualID");
    }
    
    @Override
    public int getRefreshCost() {
        return 0;
    }
    
    @Override
    public void gatherComponents(final Consumer<RitualComponent> components) {
        this.addRune(components, 1, 0, 0, EnumRuneType.AIR);
        this.addRune(components, 2, 0, 0, EnumRuneType.WATER);
        this.addRune(components, -1, 0, 0, EnumRuneType.FIRE);
        this.addRune(components, -2, 0, 0, EnumRuneType.EARTH);
        this.addRune(components, 2, 1, 0, EnumRuneType.DUSK);
        this.addRune(components, 2, 2, 0, EnumRuneType.AIR);
        this.addRune(components, 2, 3, 0, EnumRuneType.WATER);
        this.addRune(components, 2, 4, 0, EnumRuneType.FIRE);
        this.addRune(components, 1, 4, 0, EnumRuneType.EARTH);
        this.addRune(components, 0, 4, 0, EnumRuneType.DUSK);
        this.addRune(components, -1, 4, 0, EnumRuneType.AIR);
        this.addRune(components, -2, 4, 0, EnumRuneType.WATER);
        this.addRune(components, -2, 3, 0, EnumRuneType.FIRE);
        this.addRune(components, -2, 2, 0, EnumRuneType.EARTH);
        this.addRune(components, -2, 1, 0, EnumRuneType.DUSK);
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualPortal();
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        super.readFromNBT(tag);
        this.portalRitualTag = tag.func_74775_l("PortalRitualTag");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        super.writeToNBT(tag);
        tag.func_74782_a("PortalRitualTag", (NBTBase)this.portalRitualTag);
    }
    
    public IBlockState getBlockState(final World world, final int x, final int y, final int z) {
        return world.func_180495_p(new BlockPos(x, y, z));
    }
    
    public String addStringToEnd(final String input, final String toAdd) {
        return input + toAdd;
    }
}
