// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.proxies;

import thaumcraft.common.container.ContainerLogistics;
import thaumcraft.common.container.ContainerVoidSiphon;
import thaumcraft.common.container.ContainerPotionSprayer;
import thaumcraft.common.container.ContainerGolemBuilder;
import thaumcraft.common.container.ContainerFocalManipulator;
import thaumcraft.common.container.ContainerSpa;
import thaumcraft.common.container.ContainerHandMirror;
import thaumcraft.common.container.ContainerArcaneBore;
import thaumcraft.common.container.ContainerFocusPouch;
import thaumcraft.common.container.ContainerThaumatorium;
import thaumcraft.common.container.ContainerTurretAdvanced;
import thaumcraft.common.container.ContainerTurretBasic;
import thaumcraft.common.container.ContainerPech;
import net.minecraft.world.WorldServer;
import thaumcraft.common.container.ContainerSmelter;
import thaumcraft.common.container.ContainerResearchTable;
import thaumcraft.common.container.ContainerArcaneWorkbench;
import net.minecraft.util.EnumFacing;
import thaumcraft.api.golems.seals.ISealEntity;
import thaumcraft.client.gui.GuiLogistics;
import net.minecraft.util.math.RayTraceResult;
import thaumcraft.codechicken.lib.raytracer.RayTracer;
import thaumcraft.common.golems.ItemGolemBell;
import thaumcraft.client.gui.GuiVoidSiphon;
import thaumcraft.common.tiles.crafting.TileVoidSiphon;
import thaumcraft.client.gui.GuiPotionSprayer;
import thaumcraft.common.tiles.devices.TilePotionSprayer;
import thaumcraft.client.gui.GuiGolemBuilder;
import thaumcraft.common.tiles.crafting.TileGolemBuilder;
import thaumcraft.client.gui.GuiFocalManipulator;
import thaumcraft.common.tiles.crafting.TileFocalManipulator;
import thaumcraft.client.gui.GuiSpa;
import thaumcraft.common.tiles.devices.TileSpa;
import thaumcraft.client.gui.GuiFocusPouch;
import thaumcraft.client.gui.GuiHandMirror;
import thaumcraft.client.gui.GuiArcaneBore;
import thaumcraft.common.entities.construct.EntityArcaneBore;
import thaumcraft.client.gui.GuiThaumatorium;
import thaumcraft.common.tiles.crafting.TileThaumatorium;
import thaumcraft.client.gui.GuiTurretAdvanced;
import thaumcraft.common.entities.construct.EntityTurretCrossbowAdvanced;
import thaumcraft.client.gui.GuiTurretBasic;
import thaumcraft.common.entities.construct.EntityTurretCrossbow;
import thaumcraft.client.gui.GuiPech;
import thaumcraft.common.entities.monster.EntityPech;
import thaumcraft.client.gui.GuiSmelter;
import thaumcraft.common.tiles.essentia.TileSmelter;
import thaumcraft.client.gui.GuiResearchTable;
import thaumcraft.common.tiles.crafting.TileResearchTable;
import thaumcraft.client.gui.GuiResearchBrowser;
import thaumcraft.client.gui.GuiArcaneWorkbench;
import net.minecraft.util.math.BlockPos;
import thaumcraft.common.tiles.crafting.TileArcaneWorkbench;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;

public class ProxyGUI
{
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        if (world instanceof WorldClient) {
            switch (ID) {
                case 13: {
                    return new GuiArcaneWorkbench(player.field_71071_by, (TileArcaneWorkbench)world.func_175625_s(new BlockPos(x, y, z)));
                }
                case 12: {
                    return new GuiResearchBrowser();
                }
                case 10: {
                    return new GuiResearchTable(player, (TileResearchTable)world.func_175625_s(new BlockPos(x, y, z)));
                }
                case 9: {
                    return new GuiSmelter(player.field_71071_by, (TileSmelter)world.func_175625_s(new BlockPos(x, y, z)));
                }
                case 1: {
                    return new GuiPech(player.field_71071_by, world, (EntityPech)((WorldClient)world).func_73045_a(x));
                }
                case 16: {
                    return new GuiTurretBasic(player.field_71071_by, world, (EntityTurretCrossbow)((WorldClient)world).func_73045_a(x));
                }
                case 17: {
                    return new GuiTurretAdvanced(player.field_71071_by, world, (EntityTurretCrossbowAdvanced)((WorldClient)world).func_73045_a(x));
                }
                case 3: {
                    return new GuiThaumatorium(player.field_71071_by, (TileThaumatorium)world.func_175625_s(new BlockPos(x, y, z)));
                }
                case 14: {
                    return new GuiArcaneBore(player.field_71071_by, world, (EntityArcaneBore)((WorldClient)world).func_73045_a(x));
                }
                case 4: {
                    return new GuiHandMirror(player.field_71071_by, world, x, y, z);
                }
                case 5: {
                    return new GuiFocusPouch(player.field_71071_by, world, x, y, z);
                }
                case 6: {
                    return new GuiSpa(player.field_71071_by, (TileSpa)world.func_175625_s(new BlockPos(x, y, z)));
                }
                case 7: {
                    return new GuiFocalManipulator(player.field_71071_by, (TileFocalManipulator)world.func_175625_s(new BlockPos(x, y, z)));
                }
                case 19: {
                    return new GuiGolemBuilder(player.field_71071_by, (TileGolemBuilder)world.func_175625_s(new BlockPos(x, y, z)));
                }
                case 21: {
                    return new GuiPotionSprayer(player.field_71071_by, (TilePotionSprayer)world.func_175625_s(new BlockPos(x, y, z)));
                }
                case 22: {
                    return new GuiVoidSiphon(player.field_71071_by, (TileVoidSiphon)world.func_175625_s(new BlockPos(x, y, z)));
                }
                case 18: {
                    final ISealEntity se = ItemGolemBell.getSeal(player);
                    if (se != null) {
                        return se.getSeal().returnGui(world, player, new BlockPos(x, y, z), se.getSealPos().face, se);
                    }
                    break;
                }
                case 20: {
                    final RayTraceResult ray = RayTracer.retrace(player);
                    BlockPos target = null;
                    EnumFacing side = null;
                    if (ray != null && ray.field_72313_a == RayTraceResult.Type.BLOCK) {
                        target = ray.func_178782_a();
                        side = ray.field_178784_b;
                    }
                    return new GuiLogistics(player.field_71071_by, world, target, side);
                }
            }
        }
        return null;
    }
    
    public Object getServerGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        switch (ID) {
            case 13: {
                return new ContainerArcaneWorkbench(player.field_71071_by, (TileArcaneWorkbench)world.func_175625_s(new BlockPos(x, y, z)));
            }
            case 10: {
                return new ContainerResearchTable(player.field_71071_by, (TileResearchTable)world.func_175625_s(new BlockPos(x, y, z)));
            }
            case 9: {
                return new ContainerSmelter(player.field_71071_by, (TileSmelter)world.func_175625_s(new BlockPos(x, y, z)));
            }
            case 1: {
                return new ContainerPech(player.field_71071_by, world, (EntityPech)((WorldServer)world).func_73045_a(x));
            }
            case 16: {
                return new ContainerTurretBasic(player.field_71071_by, world, (EntityTurretCrossbow)((WorldServer)world).func_73045_a(x));
            }
            case 17: {
                return new ContainerTurretAdvanced(player.field_71071_by, world, (EntityTurretCrossbowAdvanced)((WorldServer)world).func_73045_a(x));
            }
            case 3: {
                return new ContainerThaumatorium(player.field_71071_by, (TileThaumatorium)world.func_175625_s(new BlockPos(x, y, z)));
            }
            case 5: {
                return new ContainerFocusPouch(player.field_71071_by, world, x, y, z);
            }
            case 14: {
                return new ContainerArcaneBore(player.field_71071_by, world, (EntityArcaneBore)((WorldServer)world).func_73045_a(x));
            }
            case 4: {
                return new ContainerHandMirror(player.field_71071_by, world, x, y, z);
            }
            case 6: {
                return new ContainerSpa(player.field_71071_by, (TileSpa)world.func_175625_s(new BlockPos(x, y, z)));
            }
            case 7: {
                return new ContainerFocalManipulator(player.field_71071_by, (TileFocalManipulator)world.func_175625_s(new BlockPos(x, y, z)));
            }
            case 19: {
                return new ContainerGolemBuilder(player.field_71071_by, (TileGolemBuilder)world.func_175625_s(new BlockPos(x, y, z)));
            }
            case 21: {
                return new ContainerPotionSprayer(player.field_71071_by, (TilePotionSprayer)world.func_175625_s(new BlockPos(x, y, z)));
            }
            case 22: {
                return new ContainerVoidSiphon(player.field_71071_by, (TileVoidSiphon)world.func_175625_s(new BlockPos(x, y, z)));
            }
            case 18: {
                final ISealEntity se = ItemGolemBell.getSeal(player);
                if (se != null) {
                    return se.getSeal().returnContainer(world, player, new BlockPos(x, y, z), se.getSealPos().face, se);
                }
                break;
            }
            case 20: {
                return new ContainerLogistics(player.field_71071_by, world);
            }
        }
        return null;
    }
}
