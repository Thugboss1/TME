// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

import java.util.List;
import java.util.Properties;
import java.io.InputStream;
import java.io.IOException;
import net.optifine.util.PropertiesOrdered;
import net.optifine.model.BlockModelUtils;

public class BetterGrass
{
    private static boolean betterGrass;
    private static boolean betterGrassPath;
    private static boolean betterMycelium;
    private static boolean betterPodzol;
    private static boolean betterGrassSnow;
    private static boolean betterMyceliumSnow;
    private static boolean betterPodzolSnow;
    private static boolean grassMultilayer;
    private static cdq spriteGrass;
    private static cdq spriteGrassSide;
    private static cdq spriteGrassPath;
    private static cdq spriteGrassPathSide;
    private static cdq spriteMycelium;
    private static cdq spritePodzol;
    private static cdq spriteSnow;
    private static boolean spritesLoaded;
    private static cfy modelCubeGrass;
    private static cfy modelGrassPath;
    private static cfy modelCubeGrassPath;
    private static cfy modelCubeMycelium;
    private static cfy modelCubePodzol;
    private static cfy modelCubeSnow;
    private static boolean modelsLoaded;
    private static final String TEXTURE_GRASS_DEFAULT = "blocks/grass_top";
    private static final String TEXTURE_GRASS_SIDE_DEFAULT = "blocks/grass_side";
    private static final String TEXTURE_GRASS_PATH_DEFAULT = "blocks/grass_path_top";
    private static final String TEXTURE_GRASS_PATH_SIDE_DEFAULT = "blocks/grass_path_side";
    private static final String TEXTURE_MYCELIUM_DEFAULT = "blocks/mycelium_top";
    private static final String TEXTURE_PODZOL_DEFAULT = "blocks/dirt_podzol_top";
    private static final String TEXTURE_SNOW_DEFAULT = "blocks/snow";
    
    public static void updateIcons(final cdp textureMap) {
        BetterGrass.spritesLoaded = false;
        BetterGrass.modelsLoaded = false;
        loadProperties(textureMap);
    }
    
    public static void update() {
        if (!BetterGrass.spritesLoaded) {
            return;
        }
        BetterGrass.modelCubeGrass = BlockModelUtils.makeModelCube(BetterGrass.spriteGrass, 0);
        if (BetterGrass.grassMultilayer) {
            final cfy modelCubeGrassSide = BlockModelUtils.makeModelCube(BetterGrass.spriteGrassSide, -1);
            BetterGrass.modelCubeGrass = BlockModelUtils.joinModelsCube(modelCubeGrassSide, BetterGrass.modelCubeGrass);
        }
        BetterGrass.modelGrassPath = BlockModelUtils.makeModel("grass_path", BetterGrass.spriteGrassPathSide, BetterGrass.spriteGrassPath);
        BetterGrass.modelCubeGrassPath = BlockModelUtils.makeModelCube(BetterGrass.spriteGrassPath, -1);
        BetterGrass.modelCubeMycelium = BlockModelUtils.makeModelCube(BetterGrass.spriteMycelium, -1);
        BetterGrass.modelCubePodzol = BlockModelUtils.makeModelCube(BetterGrass.spritePodzol, 0);
        BetterGrass.modelCubeSnow = BlockModelUtils.makeModelCube(BetterGrass.spriteSnow, -1);
        BetterGrass.modelsLoaded = true;
    }
    
    private static void loadProperties(final cdp textureMap) {
        BetterGrass.betterGrass = true;
        BetterGrass.betterGrassPath = true;
        BetterGrass.betterMycelium = true;
        BetterGrass.betterPodzol = true;
        BetterGrass.betterGrassSnow = true;
        BetterGrass.betterMyceliumSnow = true;
        BetterGrass.betterPodzolSnow = true;
        BetterGrass.spriteGrass = textureMap.a(new nf("blocks/grass_top"));
        BetterGrass.spriteGrassSide = textureMap.a(new nf("blocks/grass_side"));
        BetterGrass.spriteGrassPath = textureMap.a(new nf("blocks/grass_path_top"));
        BetterGrass.spriteGrassPathSide = textureMap.a(new nf("blocks/grass_path_side"));
        BetterGrass.spriteMycelium = textureMap.a(new nf("blocks/mycelium_top"));
        BetterGrass.spritePodzol = textureMap.a(new nf("blocks/dirt_podzol_top"));
        BetterGrass.spriteSnow = textureMap.a(new nf("blocks/snow"));
        BetterGrass.spritesLoaded = true;
        final String name = "optifine/bettergrass.properties";
        try {
            final nf locFile = new nf(name);
            if (!Config.hasResource(locFile)) {
                return;
            }
            final InputStream in = Config.getResourceStream(locFile);
            if (in == null) {
                return;
            }
            final boolean defaultConfig = Config.isFromDefaultResourcePack(locFile);
            if (defaultConfig) {
                Config.dbg("BetterGrass: Parsing default configuration " + name);
            }
            else {
                Config.dbg("BetterGrass: Parsing configuration " + name);
            }
            final Properties props = new PropertiesOrdered();
            props.load(in);
            BetterGrass.betterGrass = getBoolean(props, "grass", true);
            BetterGrass.betterGrassPath = getBoolean(props, "grass_path", true);
            BetterGrass.betterMycelium = getBoolean(props, "mycelium", true);
            BetterGrass.betterPodzol = getBoolean(props, "podzol", true);
            BetterGrass.betterGrassSnow = getBoolean(props, "grass.snow", true);
            BetterGrass.betterMyceliumSnow = getBoolean(props, "mycelium.snow", true);
            BetterGrass.betterPodzolSnow = getBoolean(props, "podzol.snow", true);
            BetterGrass.grassMultilayer = getBoolean(props, "grass.multilayer", false);
            BetterGrass.spriteGrass = registerSprite(props, "texture.grass", "blocks/grass_top", textureMap);
            BetterGrass.spriteGrassSide = registerSprite(props, "texture.grass_side", "blocks/grass_side", textureMap);
            BetterGrass.spriteGrassPath = registerSprite(props, "texture.grass_path", "blocks/grass_path_top", textureMap);
            BetterGrass.spriteGrassPathSide = registerSprite(props, "texture.grass_path_side", "blocks/grass_path_side", textureMap);
            BetterGrass.spriteMycelium = registerSprite(props, "texture.mycelium", "blocks/mycelium_top", textureMap);
            BetterGrass.spritePodzol = registerSprite(props, "texture.podzol", "blocks/dirt_podzol_top", textureMap);
            BetterGrass.spriteSnow = registerSprite(props, "texture.snow", "blocks/snow", textureMap);
        }
        catch (final IOException e) {
            Config.warn("Error reading: " + name + ", " + e.getClass().getName() + ": " + e.getMessage());
        }
    }
    
    private static cdq registerSprite(final Properties props, final String key, final String textureDefault, final cdp textureMap) {
        String texture = props.getProperty(key);
        if (texture == null) {
            texture = textureDefault;
        }
        final nf locPng = new nf("textures/" + texture + ".png");
        if (!Config.hasResource(locPng)) {
            Config.warn("BetterGrass texture not found: " + locPng);
            texture = textureDefault;
        }
        final nf locSprite = new nf(texture);
        final cdq sprite = textureMap.a(locSprite);
        return sprite;
    }
    
    public static List getFaceQuads(final amy blockAccess, final awt blockState, final et blockPos, final fa facing, final List quads) {
        if (facing == fa.b || facing == fa.a) {
            return quads;
        }
        if (!BetterGrass.modelsLoaded) {
            return quads;
        }
        final aow block = blockState.u();
        if (block instanceof asc) {
            return getFaceQuadsMycelium(blockAccess, blockState, blockPos, facing, quads);
        }
        if (block instanceof arc) {
            return getFaceQuadsGrassPath(blockAccess, blockState, blockPos, facing, quads);
        }
        if (block instanceof apy) {
            return getFaceQuadsDirt(blockAccess, blockState, blockPos, facing, quads);
        }
        if (block instanceof arb) {
            return getFaceQuadsGrass(blockAccess, blockState, blockPos, facing, quads);
        }
        return quads;
    }
    
    private static List getFaceQuadsMycelium(final amy blockAccess, final awt blockState, final et blockPos, final fa facing, final List quads) {
        final aow blockUp = blockAccess.o(blockPos.a()).u();
        final boolean snowy = blockUp == aox.aJ || blockUp == aox.aH;
        if (Config.isBetterGrassFancy()) {
            if (snowy) {
                if (BetterGrass.betterMyceliumSnow && getBlockAt(blockPos, facing, blockAccess) == aox.aH) {
                    return BetterGrass.modelCubeSnow.a(blockState, facing, 0L);
                }
            }
            else if (BetterGrass.betterMycelium && getBlockAt(blockPos.b(), facing, blockAccess) == aox.bw) {
                return BetterGrass.modelCubeMycelium.a(blockState, facing, 0L);
            }
        }
        else if (snowy) {
            if (BetterGrass.betterMyceliumSnow) {
                return BetterGrass.modelCubeSnow.a(blockState, facing, 0L);
            }
        }
        else if (BetterGrass.betterMycelium) {
            return BetterGrass.modelCubeMycelium.a(blockState, facing, 0L);
        }
        return quads;
    }
    
    private static List getFaceQuadsGrassPath(final amy blockAccess, final awt blockState, final et blockPos, final fa facing, final List quads) {
        if (!BetterGrass.betterGrassPath) {
            return quads;
        }
        if (!Config.isBetterGrassFancy()) {
            return BetterGrass.modelGrassPath.a(blockState, facing, 0L);
        }
        if (getBlockAt(blockPos.b(), facing, blockAccess) == aox.da) {
            return BetterGrass.modelGrassPath.a(blockState, facing, 0L);
        }
        return quads;
    }
    
    private static List getFaceQuadsDirt(final amy blockAccess, final awt blockState, final et blockPos, final fa facing, final List quads) {
        final aow blockTop = getBlockAt(blockPos, fa.b, blockAccess);
        if (blockState.c((axj)apy.a) == apy.a.c) {
            final boolean snowy = blockTop == aox.aJ || blockTop == aox.aH;
            if (Config.isBetterGrassFancy()) {
                if (snowy) {
                    if (BetterGrass.betterPodzolSnow && getBlockAt(blockPos, facing, blockAccess) == aox.aH) {
                        return BetterGrass.modelCubeSnow.a(blockState, facing, 0L);
                    }
                }
                else if (BetterGrass.betterPodzol) {
                    final et posSide = blockPos.b().a(facing);
                    final awt stateSide = blockAccess.o(posSide);
                    if (stateSide.u() == aox.d && stateSide.c((axj)apy.a) == apy.a.c) {
                        return BetterGrass.modelCubePodzol.a(blockState, facing, 0L);
                    }
                }
            }
            else if (snowy) {
                if (BetterGrass.betterPodzolSnow) {
                    return BetterGrass.modelCubeSnow.a(blockState, facing, 0L);
                }
            }
            else if (BetterGrass.betterPodzol) {
                return BetterGrass.modelCubePodzol.a(blockState, facing, 0L);
            }
            return quads;
        }
        if (blockTop != aox.da) {
            return quads;
        }
        if (BetterGrass.betterGrassPath && getBlockAt(blockPos, facing, blockAccess) == aox.da) {
            return BetterGrass.modelCubeGrassPath.a(blockState, facing, 0L);
        }
        return quads;
    }
    
    private static List getFaceQuadsGrass(final amy blockAccess, final awt blockState, final et blockPos, final fa facing, final List quads) {
        final aow blockUp = blockAccess.o(blockPos.a()).u();
        final boolean snowy = blockUp == aox.aJ || blockUp == aox.aH;
        if (Config.isBetterGrassFancy()) {
            if (snowy) {
                if (BetterGrass.betterGrassSnow && getBlockAt(blockPos, facing, blockAccess) == aox.aH) {
                    return BetterGrass.modelCubeSnow.a(blockState, facing, 0L);
                }
            }
            else if (BetterGrass.betterGrass && getBlockAt(blockPos.b(), facing, blockAccess) == aox.c) {
                return BetterGrass.modelCubeGrass.a(blockState, facing, 0L);
            }
        }
        else if (snowy) {
            if (BetterGrass.betterGrassSnow) {
                return BetterGrass.modelCubeSnow.a(blockState, facing, 0L);
            }
        }
        else if (BetterGrass.betterGrass) {
            return BetterGrass.modelCubeGrass.a(blockState, facing, 0L);
        }
        return quads;
    }
    
    private static aow getBlockAt(final et blockPos, final fa facing, final amy blockAccess) {
        final et pos = blockPos.a(facing);
        final aow block = blockAccess.o(pos).u();
        return block;
    }
    
    private static boolean getBoolean(final Properties props, final String key, final boolean def) {
        final String str = props.getProperty(key);
        if (str == null) {
            return def;
        }
        return Boolean.parseBoolean(str);
    }
    
    static {
        BetterGrass.betterGrass = true;
        BetterGrass.betterGrassPath = true;
        BetterGrass.betterMycelium = true;
        BetterGrass.betterPodzol = true;
        BetterGrass.betterGrassSnow = true;
        BetterGrass.betterMyceliumSnow = true;
        BetterGrass.betterPodzolSnow = true;
        BetterGrass.grassMultilayer = false;
        BetterGrass.spriteGrass = null;
        BetterGrass.spriteGrassSide = null;
        BetterGrass.spriteGrassPath = null;
        BetterGrass.spriteGrassPathSide = null;
        BetterGrass.spriteMycelium = null;
        BetterGrass.spritePodzol = null;
        BetterGrass.spriteSnow = null;
        BetterGrass.spritesLoaded = false;
        BetterGrass.modelCubeGrass = null;
        BetterGrass.modelGrassPath = null;
        BetterGrass.modelCubeGrassPath = null;
        BetterGrass.modelCubeMycelium = null;
        BetterGrass.modelCubePodzol = null;
        BetterGrass.modelCubeSnow = null;
        BetterGrass.modelsLoaded = false;
    }
}
