// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.world.structure;

import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.server.MinecraftServer;
import thecodex6824.thaumicaugmentation.common.util.maze.Maze;
import thecodex6824.thaumicaugmentation.common.util.maze.MazeGenerator;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.gen.structure.template.Template;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.world.chunk.ChunkPrimer;
import thecodex6824.thaumicaugmentation.common.util.maze.MazeCell;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Mirror;
import java.util.UUID;
import java.util.List;
import java.util.Random;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.gen.structure.template.TemplateManager;
import thecodex6824.thaumicaugmentation.common.world.ITAChunkGenerator;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.MapGenStructureIO;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;

public class EldritchSpireComponentPlacer
{
    protected static final String BASE = "spire/base_";
    protected static final String STAIR = "spire/stairs_";
    protected static final String GROUND_FLOOR = "spire/ground_floor_";
    protected static final String FIRST_FLOOR = "spire/first_floor_";
    protected static final String SECOND_FLOOR = "spire/second_floor_";
    protected static final String THIRD_FLOOR = "spire/third_floor_";
    protected static final String FOURTH_FLOOR = "spire/fourth_floor_";
    protected static final String PILLAR = "spire/pillar_";
    protected static final String PILLAR_BASE = "spire/pillar_b_";
    protected static final String CONNECTOR_MAZE = "spire/connector_maze_";
    protected static final String CONNECTOR_PRISON = "spire/connector_prison_";
    protected static final String CONNECTOR_LIBRARY = "spire/connector_library_";
    protected static final String CONNECTOR_BOSS = "spire/connector_boss_";
    protected static final String MAZE_SHELL_BL = "spire/maze/shell_bl_";
    protected static final String MAZE_SHELL_BR = "spire/maze/shell_br_";
    protected static final String MAZE_SHELL_FL = "spire/maze/shell_fl_";
    protected static final String MAZE_SHELL_FR = "spire/maze/shell_fr_";
    protected static final String MAZE_PILLAR = "spire/maze/pillar_";
    protected static final String MAZE_PILLAR_BASE = "spire/maze/pillar_b_";
    protected static final String MAZE_CELL_HALL_CROSS = "spire/maze/cell_hall_cross_";
    protected static final String MAZE_CELL_HALL_T = "spire/maze/cell_hall_t_";
    protected static final String MAZE_CELL_HALL_CORNER = "spire/maze/cell_hall_corner_";
    protected static final String MAZE_CELL_HALL_STRAIGHT = "spire/maze/cell_hall_straight_";
    protected static final String MAZE_CELL_HALL_END = "spire/maze/cell_hall_end_";
    protected static final String MAZE_CELL_ROOM_CROSS = "spire/maze/cell_room_cross_";
    protected static final String MAZE_CELL_ROOM_T = "spire/maze/cell_room_t_";
    protected static final String MAZE_CELL_ROOM_CORNER = "spire/maze/cell_room_corner_";
    protected static final String MAZE_CELL_ROOM_STRAIGHT = "spire/maze/cell_room_straight_";
    protected static final String MAZE_CELL_ROOM_END = "spire/maze/cell_room_end_";
    protected static final String MAZE_CELL_ENTRANCE_CROSS = "spire/maze/cell_entrance_cross_";
    protected static final String MAZE_CELL_ENTRANCE_T = "spire/maze/cell_entrance_t_";
    protected static final String MAZE_CELL_ENTRANCE_CORNER = "spire/maze/cell_entrance_corner_";
    protected static final String MAZE_CELL_ENTRANCE_STRAIGHT = "spire/maze/cell_entrance_straight_";
    protected static final String MAZE_CELL_ENTRANCE_END = "spire/maze/cell_entrance_end_";
    protected static final String MAZE_CELL_ROOM_END_CRAB = "spire/maze/cell_room_end_crab_";
    protected static final String MAZE_OVERLAY_ROOM = "spire/maze/cell_overlay_room_";
    protected static final String MAZE_OVERLAY_HALL = "spire/maze/cell_overlay_hall_";
    protected static final String MAZE_OVERLAY_WEB = "spire/maze/cell_overlay_web_";
    protected static final String MAZE_OVERLAY_KEY = "spire/maze/cell_overlay_key_";
    protected static final String PRISON_ENTRANCE = "spire/prison/entrance_";
    protected static final String PRISON_0 = "spire/prison/0_";
    protected static final String PRISON_0_CORNER = "spire/prison/0_cell_corner_";
    protected static final String PRISON_0_SIDE = "spire/prison/0_cell_side_";
    protected static final String PRISON_BLOCK_CONNECTOR = "spire/prison/connector_";
    protected static final String PRISON_1 = "spire/prison/1_";
    protected static final String PRISON_1_CORNER = "spire/prison/1_cell_corner_";
    protected static final String PRISON_1_SIDE = "spire/prison/1_cell_side_";
    protected static final String PRISON_EDGE = "spire/prison/cell_edge_";
    protected static final String LIBRARY_GROUND_FLOOR_FRONT = "spire/library/ground0_";
    protected static final String LIBRARY_GROUND_FLOOR_BACK = "spire/library/ground1_";
    protected static final String LIBRARY_FIRST_FLOOR_FRONT = "spire/library/first0_";
    protected static final String LIBRARY_FIRST_FLOOR_BACK = "spire/library/first1_";
    protected static final String LIBRARY_SECOND_FLOOR_FRONT = "spire/library/second0_";
    protected static final String LIBRARY_SECOND_FLOOR_BACK = "spire/library/second1_";
    protected static final String LIBRARY_BACK = "spire/library/back_";
    protected static final String LIBRARY_CORNER = "spire/library/corner_";
    protected static final String LIBRARY_SIDE_FRONT = "spire/library/side0_";
    protected static final String LIBRARY_SIDE_BACK = "spire/library/side1_";
    protected static final String LIBRARY_HALL_LOWER = "spire/library/lower_hall_";
    protected static final String LIBRARY_HALL_LOWER_BACK = "spire/library/lower_hall_back_";
    protected static final String LIBRARY_HALL_UPPER = "spire/library/upper_hall_";
    protected static final String LIBRARY_ALCOVE = "spire/library/alcove_";
    protected static final String LIBRARY_ALCOVE_KEY = "spire/library/alcove_key_";
    protected static final String LIBRARY_PILLAR = "spire/library/pillar_";
    protected static final String LIBRARY_PILLAR_BASE = "spire/library/pillar_b_";
    protected static final String BOSS = "spire/boss/boss_";
    protected static final ImmutableSet<String> TEMPLATE_PATHS;
    protected static ImmutableMap<String, Integer> templateCounts;
    
    public static void register() {
        MapGenStructureIO.func_143031_a((Class)EldritchSpireComponent.class, "est");
        MapGenStructureIO.func_143031_a((Class)EldritchSpireBaseComponent.class, "estb");
        MapGenStructureIO.func_143031_a((Class)EldritchSpireMazeComponent.class, "estm");
        MapGenStructureIO.func_143031_a((Class)EldritchSpirePillarComponent.class, "estp");
    }
    
    public static void generate(final World world, final ITAChunkGenerator generator, final TemplateManager templateManager, final BlockPos position, final Rotation rot, final Random random, final List<EldritchSpireComponent> pieces, final UUID ward) {
        final Mirror mirror = Mirror.values()[random.nextInt(Mirror.values().length)];
        final BlockPos.MutableBlockPos current = new BlockPos.MutableBlockPos(position);
        final BlockPos baseSize = generateBase(world, generator, templateManager, current, rot, mirror, random, pieces, ward);
        generateGroundFloor(world, generator, templateManager, current, baseSize, rot, mirror, random, pieces, ward);
        generateFirstFloor(world, generator, templateManager, current, baseSize, rot, mirror, random, pieces, ward);
        generateSecondFloor(world, generator, templateManager, current, baseSize, rot, mirror, random, pieces, ward);
        generateThirdFloor(world, generator, templateManager, current, baseSize, rot, mirror, random, pieces, ward);
        generateFourthFloor(world, generator, templateManager, current, baseSize, rot, mirror, random, pieces, ward);
    }
    
    protected static BlockPos transformOffset(final int x, final int z, final Rotation rot, final Mirror mi) {
        return new BlockPos((mi == Mirror.FRONT_BACK) ? (-x) : x, 0, (mi == Mirror.LEFT_RIGHT) ? (-z) : z).func_190942_a(rot);
    }
    
    protected static Rotation fromFacing(final EnumFacing face) {
        switch (face) {
            case WEST: {
                return Rotation.CLOCKWISE_90;
            }
            case NORTH: {
                return Rotation.CLOCKWISE_180;
            }
            case EAST: {
                return Rotation.COUNTERCLOCKWISE_90;
            }
            default: {
                return Rotation.NONE;
            }
        }
    }
    
    protected static String pickTemplate(final String type, final Random rand) {
        final int c = (int)EldritchSpireComponentPlacer.templateCounts.get((Object)type);
        if (c == 1) {
            return type + "0";
        }
        return type + rand.nextInt(c);
    }
    
    protected static String getCellTypeHall(final MazeCell cell) {
        switch (cell.getNumWalls()) {
            case 0: {
                return "spire/maze/cell_hall_cross_";
            }
            case 1: {
                return "spire/maze/cell_hall_t_";
            }
            case 2: {
                if (cell.isCorner()) {
                    return "spire/maze/cell_hall_corner_";
                }
                return "spire/maze/cell_hall_straight_";
            }
            case 3: {
                return "spire/maze/cell_hall_end_";
            }
            default: {
                return "spire/maze/cell_closed";
            }
        }
    }
    
    protected static String getCellTypeNormalRoom(final MazeCell cell) {
        switch (cell.getNumWalls()) {
            case 0: {
                return "spire/maze/cell_room_cross_";
            }
            case 1: {
                return "spire/maze/cell_room_t_";
            }
            case 2: {
                if (cell.isCorner()) {
                    return "spire/maze/cell_room_corner_";
                }
                return "spire/maze/cell_room_straight_";
            }
            case 3: {
                return "spire/maze/cell_room_end_";
            }
            default: {
                return "spire/maze/cell_closed";
            }
        }
    }
    
    protected static String getCellTypeCrabRoom(final MazeCell cell) {
        if (cell.getNumWalls() == 3) {
            return "spire/maze/cell_room_end_crab_";
        }
        return "spire/maze/cell_closed";
    }
    
    protected static String getCellTypeEntrance(final MazeCell cell) {
        switch (cell.getNumWalls()) {
            case 0: {
                return "spire/maze/cell_entrance_cross_";
            }
            case 1: {
                return "spire/maze/cell_entrance_t_";
            }
            case 2: {
                if (cell.isCorner()) {
                    return "spire/maze/cell_entrance_corner_";
                }
                return "spire/maze/cell_entrance_straight_";
            }
            case 3: {
                return "spire/maze/cell_entrance_end_";
            }
            default: {
                return "spire/maze/cell_closed";
            }
        }
    }
    
    private static int findGroundBlockInPrimer(final ChunkPrimer primer, final int x, final int z) {
        for (int y = 255; y >= 0; --y) {
            final IBlockState state = primer.func_177856_a(x, y, z);
            if (state.func_185904_a() != Material.field_151579_a) {
                return y;
            }
        }
        return 0;
    }
    
    public static void generateGenericPillar(final World world, final ITAChunkGenerator generator, final TemplateManager templateManager, final BlockPos.MutableBlockPos current, final Rotation rot, final Mirror mirror, final Random random, final List<EldritchSpireComponent> pieces, final UUID ward) {
        final BlockPos backup = current.func_185334_h();
        String name = pickTemplate("spire/pillar_", random);
        Template sTemplate = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", name));
        BlockPos add = transformOffset(-sTemplate.func_186259_a().func_177958_n() / 2 - 1, -sTemplate.func_186259_a().func_177952_p() / 2 - 1, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, sTemplate, name, false, current.func_185334_h(), rot, mirror, ward));
        name = pickTemplate("spire/pillar_b_", random);
        sTemplate = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", name));
        add = transformOffset(-sTemplate.func_186259_a().func_177958_n() / 2 - 1, -sTemplate.func_186259_a().func_177952_p() / 2 - 1, rot, mirror);
        current.func_181079_c(backup.func_177958_n() + add.func_177958_n(), backup.func_177956_o(), backup.func_177952_p() + add.func_177952_p());
        final ChunkPrimer primer = new ChunkPrimer();
        generator.populatePrimerWithHeightmap(current.func_177958_n() >> 4, current.func_177952_p() >> 4, primer);
        current.func_185336_p(Math.max(findGroundBlockInPrimer(primer, current.func_177958_n() & 0xF, current.func_177952_p() & 0xF), 1));
        pieces.add(new EldritchSpirePillarComponent(templateManager, sTemplate, name, false, current.func_185334_h(), rot, mirror, ward, EldritchSpirePillarComponent.PillarType.GENERIC));
        current.func_189533_g((Vec3i)backup);
    }
    
    public static BlockPos generateBase(final World world, final ITAChunkGenerator generator, final TemplateManager templateManager, final BlockPos.MutableBlockPos current, final Rotation rot, final Mirror mirror, final Random random, final List<EldritchSpireComponent> pieces, final UUID ward) {
        final BlockPos original = current.func_185334_h();
        final EldritchSpireComponent base = new EldritchSpireBaseComponent(templateManager, pickTemplate("spire/base_", random), true, original, rot, mirror, ward);
        pieces.add(base);
        final BlockPos offset = current.func_177971_a((Vec3i)transformOffset(base.getTemplate().func_186259_a().func_177958_n() / 2, base.getTemplate().func_186259_a().func_177952_p() / 2, rot, mirror));
        current.func_189533_g((Vec3i)offset);
        for (final EnumFacing f : EnumFacing.field_176754_o) {
            final EnumFacing face = rot.func_185831_a(mirror.func_185803_b(f));
            final String tName = pickTemplate("spire/stairs_", random);
            final Template template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
            BlockPos add = transformOffset(base.getTemplate().func_186259_a().func_177958_n() / 2 + 1, base.getTemplate().func_186259_a().func_177952_p() / 2 + 1, rot.func_185830_a(fromFacing(face)), mirror);
            current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
            add = transformOffset((-template.func_186259_a().func_177958_n() - base.getTemplate().func_186259_a().func_177958_n()) / 2, 0, rot.func_185830_a(fromFacing(face)), mirror);
            current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
            pieces.add(new EldritchSpireBaseComponent(templateManager, template, tName, true, current.func_185334_h(), rot.func_185830_a(fromFacing(face)), mirror, ward));
            current.func_189533_g((Vec3i)offset);
        }
        current.func_189533_g((Vec3i)original.func_177981_b(base.getTemplate().func_186259_a().func_177956_o()));
        return base.getTemplate().func_186259_a();
    }
    
    public static void generateGroundFloor(final World world, final ITAChunkGenerator generator, final TemplateManager templateManager, final BlockPos.MutableBlockPos current, final BlockPos baseSize, final Rotation rot, final Mirror mirror, final Random random, final List<EldritchSpireComponent> pieces, final UUID ward) {
        final String tName = pickTemplate("spire/ground_floor_", random);
        final Template template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        final BlockPos original = current.func_185334_h();
        final BlockPos add = transformOffset((baseSize.func_177958_n() - template.func_186259_a().func_177958_n()) / 2, (baseSize.func_177952_p() - template.func_186259_a().func_177952_p()) / 2, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        final EldritchSpireComponent floor = new EldritchSpireComponent(templateManager, template, tName, true, current.func_185334_h(), rot, mirror, ward);
        pieces.add(floor);
        current.func_189533_g((Vec3i)original.func_177981_b(floor.getTemplate().func_186259_a().func_177956_o()));
    }
    
    public static void generateFirstFloor(final World world, final ITAChunkGenerator generator, final TemplateManager templateManager, final BlockPos.MutableBlockPos current, final BlockPos baseSize, final Rotation rot, final Mirror mirror, final Random random, final List<EldritchSpireComponent> pieces, final UUID ward) {
        final String tName = pickTemplate("spire/first_floor_", random);
        final Template template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        final BlockPos original = current.func_185334_h();
        BlockPos add = transformOffset((baseSize.func_177958_n() - template.func_186259_a().func_177958_n()) / 2, (baseSize.func_177952_p() - template.func_186259_a().func_177952_p()) / 2, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        final EldritchSpireComponent floor = new EldritchSpireComponent(templateManager, template, tName, true, current.func_185334_h(), rot, mirror, ward);
        pieces.add(floor);
        final String cName = pickTemplate("spire/connector_maze_", random);
        final Template cTemplate = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", cName));
        final BlockPos backup = current.func_177971_a((Vec3i)transformOffset(0, template.func_186259_a().func_177952_p() + cTemplate.func_186259_a().func_177952_p() + 1, rot, mirror));
        add = transformOffset(template.func_186259_a().func_177958_n() / 2, template.func_186259_a().func_177952_p(), rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        add = transformOffset(cTemplate.func_186259_a().func_177958_n() / 2, cTemplate.func_186259_a().func_177952_p() - 1, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        final Rotation cRot = (mirror == Mirror.LEFT_RIGHT) ? rot.func_185830_a(Rotation.CLOCKWISE_180) : rot;
        pieces.add(new EldritchSpireComponent(templateManager, cTemplate, cName, false, current.func_185334_h(), cRot.func_185830_a(fromFacing(mirror.func_185803_b(EnumFacing.NORTH))), mirror, ward));
        current.func_189533_g((Vec3i)backup);
        generateMaze(world, generator, templateManager, current, cTemplate.func_186259_a(), rot, mirror, random, pieces, ward);
        current.func_189533_g((Vec3i)original.func_177981_b(floor.getTemplate().func_186259_a().func_177956_o()));
    }
    
    public static void generateMazePillar(final World world, final ITAChunkGenerator generator, final TemplateManager templateManager, final BlockPos.MutableBlockPos current, final Rotation rot, final Mirror mirror, final Random random, final List<EldritchSpireComponent> pieces, final UUID ward) {
        final BlockPos backup = current.func_185334_h();
        String name = pickTemplate("spire/maze/pillar_", random);
        Template sTemplate = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", name));
        BlockPos add = transformOffset(-sTemplate.func_186259_a().func_177958_n() / 2 - 1, -sTemplate.func_186259_a().func_177952_p() / 2 - 1, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, sTemplate, name, false, current.func_185334_h(), rot, mirror, ward));
        name = pickTemplate("spire/maze/pillar_b_", random);
        sTemplate = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", name));
        add = transformOffset(-sTemplate.func_186259_a().func_177958_n() / 2 - 1, -sTemplate.func_186259_a().func_177952_p() / 5 - 1, rot, mirror);
        current.func_181079_c(backup.func_177958_n() + add.func_177958_n(), backup.func_177956_o(), backup.func_177952_p() + add.func_177952_p());
        final ChunkPrimer primer = new ChunkPrimer();
        generator.populatePrimerWithHeightmap(current.func_177958_n() >> 4, current.func_177952_p() >> 4, primer);
        current.func_185336_p(Math.max(findGroundBlockInPrimer(primer, current.func_177958_n() & 0xF, current.func_177952_p() & 0xF), 1));
        pieces.add(new EldritchSpirePillarComponent(templateManager, sTemplate, name, false, current.func_185334_h(), rot, mirror, ward, EldritchSpirePillarComponent.PillarType.MAZE));
        current.func_189533_g((Vec3i)backup);
    }
    
    public static void generateMaze(final World world, final ITAChunkGenerator generator, final TemplateManager templateManager, final BlockPos.MutableBlockPos current, final BlockPos baseSize, final Rotation rot, final Mirror mirror, final Random random, final List<EldritchSpireComponent> pieces, final UUID ward) {
        BlockPos origin = current.func_185334_h().func_177979_c(4);
        String shellName = pickTemplate("spire/maze/shell_bl_", random);
        Template sTemplate = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", shellName));
        BlockPos add = transformOffset(MathHelper.func_76123_f((sTemplate.func_186259_a().func_177958_n() - baseSize.func_177958_n()) / 2.0f) + 1, sTemplate.func_186259_a().func_177952_p(), rot, mirror);
        current.func_181079_c(origin.func_177958_n() + add.func_177958_n(), origin.func_177956_o(), origin.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, sTemplate, shellName, false, current.func_185334_h(), rot, mirror, ward));
        add = transformOffset(sTemplate.func_186259_a().func_177958_n() - 4, 0, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() - 2, current.func_177952_p() + add.func_177952_p());
        generateMazePillar(world, generator, templateManager, current, (mirror != Mirror.NONE) ? rot.func_185830_a(Rotation.COUNTERCLOCKWISE_90) : rot.func_185830_a(Rotation.CLOCKWISE_90), mirror, random, pieces, ward);
        current.func_181079_c(current.func_177958_n() - add.func_177958_n(), current.func_177956_o(), current.func_177952_p() - add.func_177952_p());
        add = transformOffset(-1, sTemplate.func_186259_a().func_177952_p() - 4, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        generateMazePillar(world, generator, templateManager, current, rot.func_185830_a(Rotation.CLOCKWISE_180), mirror, random, pieces, ward);
        shellName = pickTemplate("spire/maze/shell_fl_", random);
        sTemplate = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", shellName));
        add = transformOffset(MathHelper.func_76123_f((sTemplate.func_186259_a().func_177958_n() - baseSize.func_177958_n()) / 2.0f) + 1, -1, rot, mirror);
        current.func_181079_c(origin.func_177958_n() + add.func_177958_n(), origin.func_177956_o(), origin.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, sTemplate, shellName, false, current.func_185334_h(), rot, mirror, ward));
        shellName = pickTemplate("spire/maze/shell_br_", random);
        sTemplate = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", shellName));
        add = transformOffset((-sTemplate.func_186259_a().func_177958_n() - baseSize.func_177958_n()) / 2 + 2, sTemplate.func_186259_a().func_177952_p(), rot, mirror);
        current.func_181079_c(origin.func_177958_n() + add.func_177958_n(), origin.func_177956_o(), origin.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, sTemplate, shellName, false, current.func_185334_h(), rot, mirror, ward));
        add = transformOffset(3, -2, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() - 2, current.func_177952_p() + add.func_177952_p());
        generateMazePillar(world, generator, templateManager, current, (mirror != Mirror.NONE) ? rot.func_185830_a(Rotation.CLOCKWISE_90) : rot.func_185830_a(Rotation.COUNTERCLOCKWISE_90), mirror, random, pieces, ward);
        shellName = pickTemplate("spire/maze/shell_fr_", random);
        sTemplate = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", shellName));
        add = transformOffset((-sTemplate.func_186259_a().func_177958_n() - baseSize.func_177958_n()) / 2 + 2, -1, rot, mirror);
        current.func_181079_c(origin.func_177958_n() + add.func_177958_n(), origin.func_177956_o(), origin.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, sTemplate, shellName, false, current.func_185334_h(), rot, mirror, ward));
        origin = origin.func_177971_a((Vec3i)transformOffset(sTemplate.func_186259_a().func_177958_n() + 1, sTemplate.func_186259_a().func_177952_p() + baseSize.func_177952_p() + 6, rot, mirror).func_177981_b(2));
        final Maze maze = new MazeGenerator().withSize(5, 5).generate(random);
        final int keyX = random.nextInt(maze.getWidth());
        for (int z = 0; z < maze.getLength(); ++z) {
            for (int x = 0; x < maze.getWidth(); ++x) {
                final MazeCell cell = maze.getCell(x, z);
                String cellName = null;
                String overlayName = null;
                if (z == maze.getLength() - 1 && x == maze.getWidth() / 2) {
                    cell.setWall(EnumFacing.SOUTH, false);
                    cellName = pickTemplate(getCellTypeEntrance(cell), random);
                }
                else if (z == 0 && x == keyX) {
                    cellName = pickTemplate(getCellTypeNormalRoom(cell), random);
                    overlayName = pickTemplate("spire/maze/cell_overlay_key_", random);
                }
                else if (random.nextInt(4) == 0) {
                    if (cell.getNumWalls() == 3 && random.nextInt(2) == 0) {
                        cellName = pickTemplate(getCellTypeCrabRoom(cell), random);
                    }
                    else {
                        cellName = pickTemplate(getCellTypeNormalRoom(cell), random);
                        overlayName = pickTemplate("spire/maze/cell_overlay_room_", random);
                    }
                }
                else if (cell.getNumWalls() == 3 && random.nextInt(2) == 0) {
                    cellName = pickTemplate(getCellTypeCrabRoom(cell), random);
                }
                else {
                    cellName = pickTemplate(getCellTypeHall(cell), random);
                    if (random.nextInt(8) == 0) {
                        overlayName = pickTemplate("spire/maze/cell_overlay_web_", random);
                    }
                    else {
                        overlayName = pickTemplate("spire/maze/cell_overlay_hall_", random);
                    }
                }
                Rotation adjust = Rotation.NONE;
                if (cell.getNumWalls() == 1) {
                    final EnumFacing[] field_176754_o = EnumFacing.field_176754_o;
                    final int length = field_176754_o.length;
                    int i = 0;
                    while (i < length) {
                        final EnumFacing dir = field_176754_o[i];
                        if (cell.hasWall(dir)) {
                            switch (mirror.func_185803_b(dir)) {
                                case EAST: {
                                    adjust = Rotation.CLOCKWISE_90;
                                    break;
                                }
                                case SOUTH: {
                                    adjust = Rotation.CLOCKWISE_180;
                                    break;
                                }
                                case WEST: {
                                    adjust = Rotation.COUNTERCLOCKWISE_90;
                                    break;
                                }
                            }
                            if (mirror == Mirror.LEFT_RIGHT) {
                                adjust = adjust.func_185830_a(Rotation.CLOCKWISE_180);
                                break;
                            }
                            break;
                        }
                        else {
                            ++i;
                        }
                    }
                }
                else if (cell.getNumWalls() == 2) {
                    if (cell.isCorner()) {
                        EnumFacing open1 = null;
                        EnumFacing open2 = null;
                        for (final EnumFacing dir2 : EnumFacing.field_176754_o) {
                            if (!cell.hasWall(dir2)) {
                                if (open1 != null) {
                                    open2 = mirror.func_185803_b(dir2);
                                    break;
                                }
                                open1 = mirror.func_185803_b(dir2);
                            }
                        }
                        int angle1 = (int)open1.func_185119_l();
                        int angle2 = (int)open2.func_185119_l();
                        if (mirror == Mirror.FRONT_BACK) {
                            angle1 = (angle1 + 270) % 360;
                            angle2 = (angle2 + 270) % 360;
                        }
                        else if (mirror == Mirror.LEFT_RIGHT) {
                            angle1 = (angle1 + 90) % 360;
                            angle2 = (angle2 + 90) % 360;
                        }
                        final int temp = Math.min(angle1, angle2);
                        if (temp == angle2) {
                            angle2 = angle1;
                            angle1 = temp;
                        }
                        if (angle1 == 0 && angle2 == 90) {
                            adjust = Rotation.CLOCKWISE_90;
                        }
                        else if (angle1 == 90 && angle2 == 180) {
                            adjust = Rotation.CLOCKWISE_180;
                        }
                        else if (angle1 == 180 && angle2 == 270) {
                            adjust = Rotation.COUNTERCLOCKWISE_90;
                        }
                    }
                    else {
                        final boolean wallNorth = cell.hasWall(EnumFacing.NORTH);
                        if (wallNorth) {
                            adjust = Rotation.CLOCKWISE_90;
                        }
                    }
                }
                else if (cell.getNumWalls() == 3) {
                    final EnumFacing[] field_176754_o3 = EnumFacing.field_176754_o;
                    final int length3 = field_176754_o3.length;
                    int k = 0;
                    while (k < length3) {
                        final EnumFacing dir = field_176754_o3[k];
                        if (!cell.hasWall(dir)) {
                            switch (mirror.func_185803_b(dir.func_176734_d())) {
                                case EAST: {
                                    adjust = Rotation.CLOCKWISE_90;
                                    break;
                                }
                                case SOUTH: {
                                    adjust = Rotation.CLOCKWISE_180;
                                    break;
                                }
                                case WEST: {
                                    adjust = Rotation.COUNTERCLOCKWISE_90;
                                    break;
                                }
                            }
                            if (mirror == Mirror.LEFT_RIGHT) {
                                adjust = adjust.func_185830_a(Rotation.CLOCKWISE_180);
                                break;
                            }
                            break;
                        }
                        else {
                            ++k;
                        }
                    }
                }
                int offsetX = 0;
                int offsetZ = 0;
                switch (adjust) {
                    case NONE: {
                        offsetX = 0;
                        offsetZ = 0;
                        break;
                    }
                    case CLOCKWISE_90: {
                        offsetX = 10;
                        offsetZ = 0;
                        break;
                    }
                    case CLOCKWISE_180: {
                        offsetX = 10;
                        offsetZ = 10;
                        break;
                    }
                    case COUNTERCLOCKWISE_90: {
                        offsetX = 0;
                        offsetZ = 10;
                        break;
                    }
                }
                if (mirror != Mirror.NONE) {
                    final int temp2 = offsetX;
                    offsetX = offsetZ;
                    offsetZ = temp2;
                }
                final BlockPos move = transformOffset(-11, -11, Rotation.NONE, mirror);
                final BlockPos offsets = transformOffset(offsetX, offsetZ, rot, mirror);
                Rotation transformRot = rot;
                if (mirror != Mirror.NONE) {
                    switch (rot) {
                        case CLOCKWISE_90: {
                            transformRot = Rotation.COUNTERCLOCKWISE_90;
                            break;
                        }
                        case CLOCKWISE_180: {
                            transformRot = Rotation.CLOCKWISE_180;
                            break;
                        }
                        case COUNTERCLOCKWISE_90: {
                            transformRot = Rotation.CLOCKWISE_90;
                            break;
                        }
                        default: {
                            transformRot = Rotation.NONE;
                            break;
                        }
                    }
                }
                final BlockPos xz = transformOffset(x, z, transformRot, Mirror.NONE);
                add = new BlockPos(xz.func_177958_n() * move.func_177958_n() + offsets.func_177958_n(), 0, xz.func_177952_p() * move.func_177952_p() + offsets.func_177952_p());
                final BlockPos cellLoc = origin.func_177971_a((Vec3i)add);
                pieces.add(new EldritchSpireMazeComponent(templateManager, templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", cellName)), cellName, false, cellLoc, rot.func_185830_a(adjust), mirror, ward));
                if (overlayName != null) {
                    pieces.add(new EldritchSpireMazeComponent(templateManager, templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", overlayName)), overlayName, false, cellLoc, rot.func_185830_a(adjust), mirror, ward));
                }
            }
        }
    }
    
    public static void generateSecondFloor(final World world, final ITAChunkGenerator generator, final TemplateManager templateManager, final BlockPos.MutableBlockPos current, final BlockPos baseSize, final Rotation rot, final Mirror mirror, final Random random, final List<EldritchSpireComponent> pieces, final UUID ward) {
        final String tName = pickTemplate("spire/second_floor_", random);
        final Template template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        final BlockPos original = current.func_185334_h();
        BlockPos add = transformOffset((baseSize.func_177958_n() - template.func_186259_a().func_177958_n()) / 2, (baseSize.func_177952_p() - template.func_186259_a().func_177952_p()) / 2, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        final EldritchSpireComponent floor = new EldritchSpireComponent(templateManager, template, tName, true, current.func_185334_h(), rot, mirror, ward);
        pieces.add(floor);
        final String cName = pickTemplate("spire/connector_prison_", random);
        final Template cTemplate = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", cName));
        final BlockPos backup = current.func_177971_a((Vec3i)transformOffset(cTemplate.func_186259_a().func_177958_n() / 2, 0, rot, mirror));
        add = transformOffset(template.func_186259_a().func_177958_n() / 2, 0, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        add = transformOffset(cTemplate.func_186259_a().func_177958_n() / 2, -1, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        final Rotation cRot = (mirror == Mirror.LEFT_RIGHT) ? rot.func_185830_a(Rotation.CLOCKWISE_180) : rot;
        pieces.add(new EldritchSpireComponent(templateManager, cTemplate, cName, false, current.func_185334_h(), cRot.func_185830_a(fromFacing(mirror.func_185803_b(EnumFacing.NORTH))), mirror, ward));
        current.func_189533_g((Vec3i)backup);
        generatePrison(world, generator, templateManager, current, cTemplate.func_186259_a(), rot, mirror, random, pieces, ward);
        current.func_189533_g((Vec3i)original.func_177981_b(floor.getTemplate().func_186259_a().func_177956_o()));
    }
    
    public static void generatePrison(final World world, final ITAChunkGenerator generator, final TemplateManager templateManager, final BlockPos.MutableBlockPos current, final BlockPos baseSize, final Rotation rot, final Mirror mirror, final Random random, final List<EldritchSpireComponent> pieces, final UUID ward) {
        String piece = pickTemplate("spire/prison/entrance_", random);
        Template template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", piece));
        BlockPos add = transformOffset(template.func_186259_a().func_177958_n(), -template.func_186259_a().func_177952_p() - baseSize.func_177952_p(), rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() - 3, current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, piece, false, current.func_185334_h(), rot, mirror, ward));
        final int entranceSizeX = template.func_186259_a().func_177958_n();
        add = transformOffset(template.func_186259_a().func_177958_n() / 2, 0, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        final BlockPos backup = current.func_185334_h();
        Mirror reflection = null;
        Rotation reflectedRot = rot;
        switch (mirror) {
            case NONE: {
                reflection = Mirror.FRONT_BACK;
                break;
            }
            case LEFT_RIGHT: {
                reflection = Mirror.NONE;
                reflectedRot = reflectedRot.func_185830_a(Rotation.CLOCKWISE_180);
                break;
            }
            case FRONT_BACK: {
                reflection = Mirror.NONE;
                break;
            }
            default: {
                reflection = mirror;
                break;
            }
        }
        piece = pickTemplate("spire/prison/cell_edge_", random);
        final Template edge1 = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", piece));
        add = transformOffset(edge1.func_186259_a().func_177958_n() + entranceSizeX / 2, 0, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, edge1, piece, false, current.func_185334_h(), reflectedRot, reflection, ward));
        current.func_189533_g((Vec3i)backup);
        piece = pickTemplate("spire/prison/cell_edge_", random);
        final Template edge2 = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", piece));
        add = transformOffset(-edge2.func_186259_a().func_177958_n() - entranceSizeX / 2, 0, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, edge2, piece, false, current.func_185334_h(), rot, mirror, ward));
        current.func_189533_g((Vec3i)backup);
        generatePrisonBlock0(world, generator, templateManager, current, edge1.func_186259_a(), edge2.func_186259_a(), template.func_186259_a(), rot, mirror, random, pieces, ward);
        add = transformOffset(template.func_186259_a().func_177958_n() / 2, 0, rot, mirror);
        piece = pickTemplate("spire/prison/connector_", random);
        template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", piece));
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        add = transformOffset(-template.func_186259_a().func_177958_n() / 2, -template.func_186259_a().func_177952_p(), rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() - 5, current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, piece, false, current.func_185334_h(), rot, mirror, ward));
        add = transformOffset(template.func_186259_a().func_177958_n() / 2, 0, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() + 5, current.func_177952_p() + add.func_177952_p());
        generatePrisonBlock1(world, generator, templateManager, current, template.func_186259_a(), rot, mirror, random, pieces, ward);
    }
    
    public static void generatePrisonBlock0(final World world, final ITAChunkGenerator generator, final TemplateManager templateManager, final BlockPos.MutableBlockPos current, final BlockPos edgeSize1, final BlockPos edgeSize2, final BlockPos baseSize, final Rotation rot, final Mirror mirror, final Random random, final List<EldritchSpireComponent> pieces, final UUID ward) {
        final BlockPos backup = current.func_185334_h();
        String piece = pickTemplate("spire/prison/0_cell_corner_", random);
        final Template corner1 = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", piece));
        BlockPos add = transformOffset(corner1.func_186259_a().func_177958_n() + edgeSize1.func_177958_n() + baseSize.func_177958_n() / 2, 5, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() - 1, current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, corner1, piece, false, current.func_185334_h(), rot.func_185830_a(Rotation.CLOCKWISE_180), mirror, ward));
        current.func_189533_g((Vec3i)backup);
        piece = pickTemplate("spire/prison/0_cell_corner_", random);
        final Template corner2 = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", piece));
        add = transformOffset(-corner2.func_186259_a().func_177958_n() - edgeSize2.func_177958_n() - baseSize.func_177958_n() / 2, 5, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() - 1, current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, corner2, piece, false, current.func_185334_h(), (mirror == Mirror.NONE) ? rot.func_185830_a(Rotation.COUNTERCLOCKWISE_90) : rot.func_185830_a(Rotation.CLOCKWISE_90), mirror, ward));
        current.func_189533_g((Vec3i)backup);
        piece = pickTemplate("spire/prison/0_cell_side_", random);
        final Template side1 = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", piece));
        add = transformOffset(corner1.func_186259_a().func_177958_n() + edgeSize1.func_177958_n() + baseSize.func_177958_n() / 2, -side1.func_186259_a().func_177958_n() - corner1.func_186259_a().func_177952_p() / 2, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, side1, piece, false, current.func_185334_h(), (mirror == Mirror.NONE) ? rot.func_185830_a(Rotation.CLOCKWISE_90) : rot.func_185830_a(Rotation.COUNTERCLOCKWISE_90), mirror, ward));
        current.func_189533_g((Vec3i)backup);
        piece = pickTemplate("spire/prison/0_cell_side_", random);
        final Template side2 = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", piece));
        add = transformOffset(-corner2.func_186259_a().func_177958_n() - edgeSize2.func_177958_n() - baseSize.func_177958_n() / 2, -corner1.func_186259_a().func_177952_p() / 2 - 1, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, side2, piece, false, current.func_185334_h(), (mirror == Mirror.NONE) ? rot.func_185830_a(Rotation.COUNTERCLOCKWISE_90) : rot.func_185830_a(Rotation.CLOCKWISE_90), mirror, ward));
        current.func_189533_g((Vec3i)backup);
        piece = pickTemplate("spire/prison/0_cell_corner_", random);
        final Template corner3 = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", piece));
        add = transformOffset(corner3.func_186259_a().func_177958_n() + edgeSize1.func_177958_n() + baseSize.func_177958_n() / 2, -corner3.func_186259_a().func_177952_p() - side1.func_186259_a().func_177958_n() - corner1.func_186259_a().func_177952_p() / 2, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() - 1, current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, corner3, piece, false, current.func_185334_h(), (mirror == Mirror.NONE) ? rot.func_185830_a(Rotation.CLOCKWISE_90) : rot.func_185830_a(Rotation.COUNTERCLOCKWISE_90), mirror, ward));
        current.func_189533_g((Vec3i)backup);
        piece = pickTemplate("spire/prison/0_cell_corner_", random);
        final Template corner4 = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", piece));
        add = transformOffset(-corner4.func_186259_a().func_177958_n() - edgeSize2.func_177958_n() - baseSize.func_177958_n() / 2, -corner4.func_186259_a().func_177952_p() - side2.func_186259_a().func_177958_n() - corner2.func_186259_a().func_177952_p() / 2, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() - 1, current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, corner4, piece, false, current.func_185334_h(), rot, mirror, ward));
        current.func_189533_g((Vec3i)backup);
        piece = pickTemplate("spire/prison/0_", random);
        final Template template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", piece));
        add = transformOffset(-template.func_186259_a().func_177958_n() / 2, -template.func_186259_a().func_177952_p(), rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() - 5, current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, piece, false, current.func_185334_h(), rot, mirror, ward));
        add = transformOffset(template.func_186259_a().func_177958_n() / 2 - baseSize.func_177958_n() / 2, 0, rot, mirror);
        final BlockPos resume = new BlockPos(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() + 5, current.func_177952_p() + add.func_177952_p());
        add = transformOffset(template.func_186259_a().func_177958_n() / 2 + 1, template.func_186259_a().func_177952_p() / 2 + 1, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() - 1, current.func_177952_p() + add.func_177952_p());
        generateGenericPillar(world, generator, templateManager, current, rot, mirror, random, pieces, ward);
        current.func_189533_g((Vec3i)resume);
    }
    
    public static void generatePrisonBlock1(final World world, final ITAChunkGenerator generator, final TemplateManager templateManager, final BlockPos.MutableBlockPos current, final BlockPos baseSize, final Rotation rot, final Mirror mirror, final Random random, final List<EldritchSpireComponent> pieces, final UUID ward) {
        final BlockPos backup = current.func_185334_h();
        String piece = pickTemplate("spire/prison/1_cell_corner_", random);
        final Template corner1 = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", piece));
        BlockPos add = transformOffset(corner1.func_186259_a().func_177958_n() + baseSize.func_177958_n() / 2, 5, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() - 1, current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, corner1, piece, false, current.func_185334_h(), rot.func_185830_a(Rotation.CLOCKWISE_180), mirror, ward));
        current.func_189533_g((Vec3i)backup);
        piece = pickTemplate("spire/prison/1_cell_corner_", random);
        final Template corner2 = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", piece));
        add = transformOffset(-corner2.func_186259_a().func_177958_n() - baseSize.func_177958_n() / 2, 5, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() - 1, current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, corner2, piece, false, current.func_185334_h(), (mirror == Mirror.NONE) ? rot.func_185830_a(Rotation.COUNTERCLOCKWISE_90) : rot.func_185830_a(Rotation.CLOCKWISE_90), mirror, ward));
        current.func_189533_g((Vec3i)backup);
        piece = pickTemplate("spire/prison/1_cell_side_", random);
        final Template side1 = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", piece));
        add = transformOffset(corner1.func_186259_a().func_177958_n() + baseSize.func_177958_n() / 2, -side1.func_186259_a().func_177958_n() - corner1.func_186259_a().func_177952_p() / 2, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, side1, piece, false, current.func_185334_h(), (mirror == Mirror.NONE) ? rot.func_185830_a(Rotation.CLOCKWISE_90) : rot.func_185830_a(Rotation.COUNTERCLOCKWISE_90), mirror, ward));
        current.func_189533_g((Vec3i)backup);
        piece = pickTemplate("spire/prison/1_cell_side_", random);
        final Template side2 = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", piece));
        add = transformOffset(-corner2.func_186259_a().func_177958_n() - baseSize.func_177958_n() / 2, -corner1.func_186259_a().func_177952_p() / 2 - 1, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, side2, piece, false, current.func_185334_h(), (mirror == Mirror.NONE) ? rot.func_185830_a(Rotation.COUNTERCLOCKWISE_90) : rot.func_185830_a(Rotation.CLOCKWISE_90), mirror, ward));
        current.func_189533_g((Vec3i)backup);
        piece = pickTemplate("spire/prison/1_cell_corner_", random);
        final Template corner3 = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", piece));
        add = transformOffset(corner3.func_186259_a().func_177958_n() + baseSize.func_177958_n() / 2, -corner3.func_186259_a().func_177952_p() - side1.func_186259_a().func_177958_n() - corner1.func_186259_a().func_177952_p() / 2, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() - 1, current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, corner3, piece, false, current.func_185334_h(), (mirror == Mirror.NONE) ? rot.func_185830_a(Rotation.CLOCKWISE_90) : rot.func_185830_a(Rotation.COUNTERCLOCKWISE_90), mirror, ward));
        current.func_189533_g((Vec3i)backup);
        piece = pickTemplate("spire/prison/1_cell_corner_", random);
        final Template corner4 = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", piece));
        add = transformOffset(-corner4.func_186259_a().func_177958_n() - baseSize.func_177958_n() / 2, -corner4.func_186259_a().func_177952_p() - side2.func_186259_a().func_177958_n() - corner2.func_186259_a().func_177952_p() / 2, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() - 1, current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, corner4, piece, false, current.func_185334_h(), rot, mirror, ward));
        current.func_189533_g((Vec3i)backup);
        piece = pickTemplate("spire/prison/1_cell_side_", random);
        final Template side3 = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", piece));
        add = transformOffset(-side3.func_186259_a().func_177958_n() / 2, -corner4.func_186259_a().func_177952_p() - side2.func_186259_a().func_177958_n() - corner2.func_186259_a().func_177952_p() / 2, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, side3, piece, false, current.func_185334_h(), rot, mirror, ward));
        current.func_189533_g((Vec3i)backup);
        piece = pickTemplate("spire/prison/1_", random);
        final Template template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", piece));
        add = transformOffset(-template.func_186259_a().func_177958_n() / 2, -template.func_186259_a().func_177952_p(), rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() - 5, current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, piece, false, current.func_185334_h(), rot, mirror, ward));
        add = transformOffset(template.func_186259_a().func_177958_n() / 2 + 1, template.func_186259_a().func_177952_p() / 2 + 1, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() - 1, current.func_177952_p() + add.func_177952_p());
        generateGenericPillar(world, generator, templateManager, current, rot, mirror, random, pieces, ward);
    }
    
    public static void generateThirdFloor(final World world, final ITAChunkGenerator generator, final TemplateManager templateManager, final BlockPos.MutableBlockPos current, final BlockPos baseSize, final Rotation rot, final Mirror mirror, final Random random, final List<EldritchSpireComponent> pieces, final UUID ward) {
        final String tName = pickTemplate("spire/third_floor_", random);
        final Template template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        final BlockPos original = current.func_185334_h();
        BlockPos add = transformOffset((baseSize.func_177958_n() - template.func_186259_a().func_177958_n()) / 2, (baseSize.func_177952_p() - template.func_186259_a().func_177952_p()) / 2, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        final EldritchSpireComponent floor = new EldritchSpireComponent(templateManager, template, tName, true, current.func_185334_h(), rot, mirror, ward);
        pieces.add(floor);
        final String cName = pickTemplate("spire/connector_library_", random);
        final Template cTemplate = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", cName));
        final BlockPos backup = current.func_177971_a((Vec3i)transformOffset(-template.func_186259_a().func_177952_p() - cTemplate.func_186259_a().func_177952_p(), 0, rot, mirror));
        add = transformOffset(0, template.func_186259_a().func_177952_p() / 2, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        add = transformOffset(-cTemplate.func_186259_a().func_177952_p(), cTemplate.func_186259_a().func_177958_n() / 2, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        final Rotation cRot = (mirror == Mirror.LEFT_RIGHT) ? rot.func_185830_a(Rotation.CLOCKWISE_180) : rot;
        pieces.add(new EldritchSpireComponent(templateManager, cTemplate, cName, false, current.func_185334_h(), cRot.func_185830_a(fromFacing(mirror.func_185803_b(EnumFacing.EAST))), mirror, ward));
        current.func_189533_g((Vec3i)backup);
        generateLibrary(world, generator, templateManager, current, cTemplate.func_186259_a(), rot, mirror, random, pieces, ward);
        current.func_189533_g((Vec3i)original.func_177981_b(floor.getTemplate().func_186259_a().func_177956_o()));
    }
    
    public static void generateLibraryPillar(final World world, final ITAChunkGenerator generator, final TemplateManager templateManager, final BlockPos.MutableBlockPos current, final Rotation rot, final Mirror mirror, final Random random, final List<EldritchSpireComponent> pieces, final UUID ward) {
        final BlockPos backup = current.func_185334_h();
        String name = pickTemplate("spire/library/pillar_", random);
        Template sTemplate = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", name));
        BlockPos add = transformOffset(-sTemplate.func_186259_a().func_177958_n() / 2 - 1, -sTemplate.func_186259_a().func_177952_p() / 2 - 1, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, sTemplate, name, false, current.func_185334_h(), rot, mirror, ward));
        name = pickTemplate("spire/library/pillar_b_", random);
        sTemplate = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", name));
        add = transformOffset(-sTemplate.func_186259_a().func_177958_n() / 2 - 1, -sTemplate.func_186259_a().func_177952_p() / 2 + 2, rot, mirror);
        current.func_181079_c(backup.func_177958_n() + add.func_177958_n(), backup.func_177956_o(), backup.func_177952_p() + add.func_177952_p());
        final ChunkPrimer primer = new ChunkPrimer();
        generator.populatePrimerWithHeightmap(current.func_177958_n() >> 4, current.func_177952_p() >> 4, primer);
        current.func_185336_p(Math.max(findGroundBlockInPrimer(primer, current.func_177958_n() & 0xF, current.func_177952_p() & 0xF), 1));
        pieces.add(new EldritchSpirePillarComponent(templateManager, sTemplate, name, false, current.func_185334_h(), rot, mirror, ward, EldritchSpirePillarComponent.PillarType.LIBRARY));
        current.func_189533_g((Vec3i)backup);
    }
    
    public static void generateLibrary(final World world, final ITAChunkGenerator generator, final TemplateManager templateManager, final BlockPos.MutableBlockPos current, final BlockPos connectorSize, final Rotation rot, final Mirror mirror, final Random random, final List<EldritchSpireComponent> pieces, final UUID ward) {
        final BlockPos backup = current.func_185334_h();
        String tName = pickTemplate("spire/library/ground0_", random);
        Template template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        BlockPos add = transformOffset(-connectorSize.func_177952_p() / 2 - 1, -2, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() - 3, current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), rot, mirror, ward));
        final BlockPos.MutableBlockPos mainSize = new BlockPos.MutableBlockPos(template.func_186259_a());
        tName = pickTemplate("spire/library/ground1_", random);
        template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        add = transformOffset(-template.func_186259_a().func_177952_p() - 1, 0, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), rot, mirror, ward));
        tName = pickTemplate("spire/library/back_", random);
        template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        add = transformOffset(-template.func_186259_a().func_177958_n(), template.func_186259_a().func_177952_p() / 2 - 1, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() + 13, current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), rot, mirror, ward));
        final int backSizeZ = template.func_186259_a().func_177952_p();
        final BlockPos cornerSideBackup = current.func_185334_h();
        tName = pickTemplate("spire/library/corner_", random);
        template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        add = transformOffset(0, template.func_186259_a().func_177952_p() - (template.func_186259_a().func_177952_p() - backSizeZ), rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() - 11, current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), rot, mirror, ward));
        current.func_189533_g((Vec3i)backup);
        tName = pickTemplate("spire/library/side0_", random);
        template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        add = transformOffset(-connectorSize.func_177952_p() / 2 - 1, backSizeZ + template.func_186259_a().func_177952_p() + 1, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() + 13, current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), rot, mirror, ward));
        final BlockPos sideSize = template.func_186259_a();
        tName = pickTemplate("spire/library/side1_", random);
        template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        add = transformOffset(-template.func_186259_a().func_177958_n(), 0, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), rot, mirror, ward));
        Mirror reflection = null;
        Rotation reflectedRot = rot;
        switch (mirror) {
            case NONE: {
                reflection = Mirror.LEFT_RIGHT;
                break;
            }
            case LEFT_RIGHT: {
                reflection = Mirror.NONE;
                break;
            }
            case FRONT_BACK: {
                reflection = Mirror.NONE;
                reflectedRot = reflectedRot.func_185830_a(Rotation.CLOCKWISE_180);
                break;
            }
            default: {
                reflection = mirror;
                break;
            }
        }
        current.func_189533_g((Vec3i)cornerSideBackup);
        tName = pickTemplate("spire/library/corner_", random);
        template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        add = transformOffset(0, -1, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() - 11, current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), reflectedRot, reflection, ward));
        current.func_189533_g((Vec3i)backup);
        tName = pickTemplate("spire/library/side0_", random);
        template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        add = transformOffset(-connectorSize.func_177952_p() / 2 - 1, -3, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() + 13, current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), reflectedRot, reflection, ward));
        tName = pickTemplate("spire/library/side1_", random);
        template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        add = transformOffset(-template.func_186259_a().func_177958_n(), 0, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), reflectedRot, reflection, ward));
        current.func_189533_g((Vec3i)backup);
        tName = pickTemplate("spire/library/lower_hall_", random);
        template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        add = transformOffset(connectorSize.func_177952_p() / 2, -template.func_186259_a().func_177952_p() - 2, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() - 2, current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), rot, mirror, ward));
        BlockPos pillarTemp = current.func_185334_h();
        add = transformOffset(template.func_186259_a().func_177958_n() / 2 + 1, 5, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() - 2, current.func_177952_p() + add.func_177952_p());
        generateLibraryPillar(world, generator, templateManager, current, rot, mirror, random, pieces, ward);
        current.func_189533_g((Vec3i)pillarTemp);
        tName = pickTemplate("spire/library/lower_hall_", random);
        template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        add = transformOffset(-template.func_186259_a().func_177958_n(), 0, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), rot, mirror, ward));
        tName = pickTemplate("spire/library/lower_hall_back_", random);
        template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        add = transformOffset(-template.func_186259_a().func_177958_n(), 0, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), rot, mirror, ward));
        add = transformOffset(template.func_186259_a().func_177958_n() / 2 + 1, 5, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() - 2, current.func_177952_p() + add.func_177952_p());
        generateLibraryPillar(world, generator, templateManager, current, rot, mirror, random, pieces, ward);
        current.func_189533_g((Vec3i)backup);
        tName = pickTemplate("spire/library/lower_hall_", random);
        template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        add = transformOffset(connectorSize.func_177952_p() / 2, mainSize.func_177952_p() + template.func_186259_a().func_177952_p() - 3, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() - 2, current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), reflectedRot, reflection, ward));
        pillarTemp = current.func_185334_h();
        add = transformOffset(template.func_186259_a().func_177958_n() / 2 + 1, 5, reflectedRot, reflection);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() - 2, current.func_177952_p() + add.func_177952_p());
        generateLibraryPillar(world, generator, templateManager, current, reflectedRot, reflection, random, pieces, ward);
        current.func_189533_g((Vec3i)pillarTemp);
        tName = pickTemplate("spire/library/lower_hall_", random);
        template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        add = transformOffset(-template.func_186259_a().func_177958_n(), 0, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), reflectedRot, reflection, ward));
        tName = pickTemplate("spire/library/lower_hall_back_", random);
        template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        add = transformOffset(-template.func_186259_a().func_177958_n(), 0, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), reflectedRot, reflection, ward));
        add = transformOffset(template.func_186259_a().func_177958_n() / 2 + 1, 5, reflectedRot, reflection);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() - 2, current.func_177952_p() + add.func_177952_p());
        generateLibraryPillar(world, generator, templateManager, current, reflectedRot, reflection, random, pieces, ward);
        current.func_189533_g((Vec3i)backup);
        tName = pickTemplate("spire/library/upper_hall_", random);
        template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        add = transformOffset(template.func_186259_a().func_177958_n() - 2, -template.func_186259_a().func_177952_p() - sideSize.func_177952_p() - 2, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() + 14, current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), rot, mirror, ward));
        for (int i = 0; i < 2; ++i) {
            tName = pickTemplate("spire/library/upper_hall_", random);
            template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
            add = transformOffset(-template.func_186259_a().func_177958_n() - 8, 0, rot, mirror);
            current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
            pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), rot, mirror, ward));
        }
        current.func_189533_g((Vec3i)backup);
        tName = pickTemplate("spire/library/upper_hall_", random);
        template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        add = transformOffset(template.func_186259_a().func_177958_n() - 2, mainSize.func_177952_p() + template.func_186259_a().func_177952_p() + sideSize.func_177952_p() - 3, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() + 14, current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), reflectedRot, reflection, ward));
        for (int i = 0; i < 2; ++i) {
            tName = pickTemplate("spire/library/upper_hall_", random);
            template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
            add = transformOffset(-template.func_186259_a().func_177958_n() - 8, 0, rot, mirror);
            current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
            pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), reflectedRot, reflection, ward));
        }
        current.func_189533_g((Vec3i)backup);
        tName = pickTemplate("spire/library/first0_", random);
        template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        add = transformOffset(-connectorSize.func_177952_p() / 2 - 1, -2, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() + mainSize.func_177956_o() - 3, current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), rot, mirror, ward));
        tName = pickTemplate("spire/library/first1_", random);
        template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        add = transformOffset(-template.func_186259_a().func_177952_p() - 1, 0, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), rot, mirror, ward));
        final int heightAdd = template.func_186259_a().func_177956_o();
        final int keyAlcove = random.nextInt(14);
        current.func_189533_g((Vec3i)backup);
        tName = pickTemplate((keyAlcove == 0) ? "spire/library/alcove_key_" : "spire/library/alcove_", random);
        template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        add = transformOffset(connectorSize.func_177952_p() / 2 + template.func_186259_a().func_177958_n() + 1, -template.func_186259_a().func_177952_p() - 2, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() + mainSize.func_177956_o() + template.func_186259_a().func_177956_o() - 2, current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), rot, mirror, ward));
        for (int j = 1; j < 6; ++j) {
            tName = pickTemplate((keyAlcove == j) ? "spire/library/alcove_key_" : "spire/library/alcove_", random);
            template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
            add = transformOffset(-template.func_186259_a().func_177958_n() - ((j == 3) ? 2 : 1), 0, rot, mirror);
            current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
            pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), rot, mirror, ward));
        }
        current.func_189533_g((Vec3i)backup);
        tName = pickTemplate((keyAlcove == 6) ? "spire/library/alcove_key_" : "spire/library/alcove_", random);
        template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        add = transformOffset(connectorSize.func_177952_p() / 2 + template.func_186259_a().func_177958_n() + 1, mainSize.func_177952_p() + template.func_186259_a().func_177952_p() / 2, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() + mainSize.func_177956_o() + template.func_186259_a().func_177956_o() - 2, current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), reflectedRot, reflection, ward));
        for (int j = 7; j < 12; ++j) {
            tName = pickTemplate((keyAlcove == j) ? "spire/library/alcove_key_" : "spire/library/alcove_", random);
            template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
            add = transformOffset(-template.func_186259_a().func_177958_n() - ((j == 9) ? 2 : 1), 0, rot, mirror);
            current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
            pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), reflectedRot, reflection, ward));
        }
        current.func_189533_g((Vec3i)backup);
        tName = pickTemplate((keyAlcove == 12) ? "spire/library/alcove_key_" : "spire/library/alcove_", random);
        template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        add = transformOffset(-connectorSize.func_177952_p() / 2 - mainSize.func_177958_n() - template.func_186259_a().func_177952_p() - 1, template.func_186259_a().func_177958_n() + 5, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() + mainSize.func_177956_o() + template.func_186259_a().func_177956_o() - 2, current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), (mirror == Mirror.NONE) ? rot.func_185830_a(Rotation.COUNTERCLOCKWISE_90) : rot.func_185830_a(Rotation.CLOCKWISE_90), mirror, ward));
        tName = pickTemplate((keyAlcove == 13) ? "spire/library/alcove_key_" : "spire/library/alcove_", random);
        template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        add = transformOffset(0, template.func_186259_a().func_177958_n() + 1, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), (mirror == Mirror.NONE) ? rot.func_185830_a(Rotation.COUNTERCLOCKWISE_90) : rot.func_185830_a(Rotation.CLOCKWISE_90), mirror, ward));
        mainSize.func_185336_p(mainSize.func_177956_o() + heightAdd);
        current.func_189533_g((Vec3i)backup);
        tName = pickTemplate("spire/library/second0_", random);
        template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        add = transformOffset(-connectorSize.func_177952_p() / 2 - 1, -2, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() + mainSize.func_177956_o() - 3, current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), rot, mirror, ward));
        tName = pickTemplate("spire/library/second1_", random);
        template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        add = transformOffset(-template.func_186259_a().func_177952_p() - 1, 0, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, template, tName, false, current.func_185334_h(), rot, mirror, ward));
    }
    
    public static void generateFourthFloor(final World world, final ITAChunkGenerator generator, final TemplateManager templateManager, final BlockPos.MutableBlockPos current, final BlockPos baseSize, final Rotation rot, final Mirror mirror, final Random random, final List<EldritchSpireComponent> pieces, final UUID ward) {
        final String tName = pickTemplate("spire/fourth_floor_", random);
        final Template template = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", tName));
        final BlockPos original = current.func_185334_h();
        BlockPos add = transformOffset((baseSize.func_177958_n() - template.func_186259_a().func_177958_n()) / 2, (baseSize.func_177952_p() - template.func_186259_a().func_177952_p()) / 2, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        final EldritchSpireComponent floor = new EldritchSpireComponent(templateManager, template, tName, true, current.func_185334_h(), rot, mirror, ward);
        pieces.add(floor);
        final String cName = pickTemplate("spire/connector_boss_", random);
        final Template cTemplate = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", cName));
        final BlockPos backup = current.func_177971_a((Vec3i)transformOffset(template.func_186259_a().func_177952_p() + cTemplate.func_186259_a().func_177952_p() + 1, 0, rot, mirror));
        add = transformOffset(template.func_186259_a().func_177958_n(), template.func_186259_a().func_177952_p() / 2, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        add = transformOffset(cTemplate.func_186259_a().func_177952_p() - 1, -cTemplate.func_186259_a().func_177958_n() / 2, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o(), current.func_177952_p() + add.func_177952_p());
        final Rotation cRot = (mirror == Mirror.LEFT_RIGHT) ? rot.func_185830_a(Rotation.CLOCKWISE_180) : rot;
        pieces.add(new EldritchSpireComponent(templateManager, cTemplate, cName, false, current.func_185334_h(), cRot.func_185830_a(fromFacing(mirror.func_185803_b(EnumFacing.WEST))), mirror, ward));
        current.func_189533_g((Vec3i)backup);
        generateBossRoom(world, generator, templateManager, current, cTemplate.func_186259_a(), rot, mirror, random, pieces, ward);
        current.func_189533_g((Vec3i)original.func_177981_b(floor.getTemplate().func_186259_a().func_177956_o()));
    }
    
    public static void generateBossRoom(final World world, final ITAChunkGenerator generator, final TemplateManager templateManager, final BlockPos.MutableBlockPos current, final BlockPos baseSize, final Rotation rot, final Mirror mirror, final Random random, final List<EldritchSpireComponent> pieces, final UUID ward) {
        final String bossName = pickTemplate("spire/boss/boss_", random);
        final Template bTemplate = templateManager.func_189942_b(FMLCommonHandler.instance().getMinecraftServerInstance(), new ResourceLocation("thaumicaugmentation", bossName));
        BlockPos add = transformOffset(-1, -2, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() - 2, current.func_177952_p() + add.func_177952_p());
        pieces.add(new EldritchSpireComponent(templateManager, bTemplate, bossName, false, current.func_185334_h(), rot, mirror, ward));
        add = transformOffset(bTemplate.func_186259_a().func_177958_n() / 2 + 1, bTemplate.func_186259_a().func_177952_p() / 2 + 1, rot, mirror);
        current.func_181079_c(current.func_177958_n() + add.func_177958_n(), current.func_177956_o() - 1, current.func_177952_p() + add.func_177952_p());
        generateGenericPillar(world, generator, templateManager, current, rot, mirror, random, pieces, ward);
    }
    
    public static void findTemplateVariants(final TemplateManager manager) {
        final ImmutableMap.Builder<String, Integer> builder = (ImmutableMap.Builder<String, Integer>)ImmutableMap.builder();
        final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        for (final String s : EldritchSpireComponentPlacer.TEMPLATE_PATHS) {
            int i;
            for (i = 0; manager.func_189942_b(server, new ResourceLocation("thaumicaugmentation", s + i)) != null; ++i) {}
            builder.put((Object)s, (Object)i);
        }
        EldritchSpireComponentPlacer.templateCounts = (ImmutableMap<String, Integer>)builder.build();
    }
    
    static {
        TEMPLATE_PATHS = ImmutableSet.builder().add((Object[])new String[] { "spire/base_", "spire/stairs_", "spire/ground_floor_", "spire/first_floor_", "spire/second_floor_", "spire/third_floor_", "spire/fourth_floor_", "spire/connector_maze_", "spire/pillar_", "spire/pillar_b_", "spire/connector_prison_", "spire/connector_library_", "spire/connector_boss_", "spire/maze/shell_bl_", "spire/maze/shell_br_", "spire/maze/shell_fl_", "spire/maze/shell_fr_", "spire/maze/pillar_", "spire/maze/pillar_b_", "spire/maze/cell_hall_cross_", "spire/maze/cell_hall_t_", "spire/maze/cell_hall_corner_", "spire/maze/cell_hall_straight_", "spire/maze/cell_hall_end_", "spire/maze/cell_room_cross_", "spire/maze/cell_room_t_", "spire/maze/cell_room_corner_", "spire/maze/cell_room_straight_", "spire/maze/cell_room_end_", "spire/maze/cell_entrance_cross_", "spire/maze/cell_entrance_t_", "spire/maze/cell_entrance_corner_", "spire/maze/cell_entrance_straight_", "spire/maze/cell_entrance_end_", "spire/maze/cell_room_end_crab_", "spire/maze/cell_overlay_room_", "spire/maze/cell_overlay_hall_", "spire/maze/cell_overlay_web_", "spire/maze/cell_overlay_key_", "spire/prison/entrance_", "spire/prison/0_", "spire/prison/0_cell_corner_", "spire/prison/0_cell_side_", "spire/prison/connector_", "spire/prison/1_", "spire/prison/1_cell_corner_", "spire/prison/1_cell_side_", "spire/prison/cell_edge_", "spire/library/ground0_", "spire/library/ground1_", "spire/library/first0_", "spire/library/first1_", "spire/library/second0_", "spire/library/second1_", "spire/library/back_", "spire/library/corner_", "spire/library/side0_", "spire/library/side1_", "spire/library/lower_hall_", "spire/library/lower_hall_back_", "spire/library/upper_hall_", "spire/library/alcove_", "spire/library/alcove_key_", "spire/library/pillar_", "spire/library/pillar_b_", "spire/boss/boss_" }).build();
        EldritchSpireComponentPlacer.templateCounts = (ImmutableMap<String, Integer>)ImmutableMap.of();
    }
}
