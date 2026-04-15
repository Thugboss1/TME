// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.block.expand;

import crafttweaker.mc1120.block.MCMaterial;
import net.minecraft.block.material.Material;
import stanhebben.zenscript.annotations.ZenMethodStatic;
import crafttweaker.api.block.IMaterial;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.block.IMaterial")
@ZenRegister
public class ExpandMaterial
{
    public static final IMaterial AIR;
    public static final IMaterial ANVIL;
    public static final IMaterial BARRIER;
    public static final IMaterial CACTUS;
    public static final IMaterial CAKE;
    public static final IMaterial CARPET;
    public static final IMaterial CIRCUITS;
    public static final IMaterial CLAY;
    public static final IMaterial CLOTH;
    public static final IMaterial CORAL;
    public static final IMaterial CRAFTED_SNOW;
    public static final IMaterial DRAGON_EGG;
    public static final IMaterial FIRE;
    public static final IMaterial GLASS;
    public static final IMaterial GOURD;
    public static final IMaterial GRASS;
    public static final IMaterial GROUND;
    public static final IMaterial ICE;
    public static final IMaterial IRON;
    public static final IMaterial LAVA;
    public static final IMaterial LEAVES;
    public static final IMaterial PACKED_ICE;
    public static final IMaterial PISTON;
    public static final IMaterial PLANTS;
    public static final IMaterial PORTAL;
    public static final IMaterial REDSTONE_LIGHT;
    public static final IMaterial ROCK;
    public static final IMaterial SAND;
    public static final IMaterial SNOW;
    public static final IMaterial SPONGE;
    public static final IMaterial STRUCTURE_VOID;
    public static final IMaterial TNT;
    public static final IMaterial VINE;
    public static final IMaterial WATER;
    public static final IMaterial WEB;
    public static final IMaterial WOOD;
    
    @ZenMethodStatic
    public static IMaterial air() {
        return ExpandMaterial.AIR;
    }
    
    @ZenMethodStatic
    public static IMaterial anvil() {
        return ExpandMaterial.ANVIL;
    }
    
    @ZenMethodStatic
    public static IMaterial barrier() {
        return ExpandMaterial.BARRIER;
    }
    
    @ZenMethodStatic
    public static IMaterial cactus() {
        return ExpandMaterial.CACTUS;
    }
    
    @ZenMethodStatic
    public static IMaterial cake() {
        return ExpandMaterial.CAKE;
    }
    
    @ZenMethodStatic
    public static IMaterial carpet() {
        return ExpandMaterial.CARPET;
    }
    
    @ZenMethodStatic
    public static IMaterial circuits() {
        return ExpandMaterial.CIRCUITS;
    }
    
    @ZenMethodStatic
    public static IMaterial clay() {
        return ExpandMaterial.CLAY;
    }
    
    @ZenMethodStatic
    public static IMaterial cloth() {
        return ExpandMaterial.CLOTH;
    }
    
    @ZenMethodStatic
    public static IMaterial coral() {
        return ExpandMaterial.CORAL;
    }
    
    @ZenMethodStatic
    public static IMaterial craftedSnow() {
        return ExpandMaterial.CRAFTED_SNOW;
    }
    
    @ZenMethodStatic
    public static IMaterial dragonEgg() {
        return ExpandMaterial.DRAGON_EGG;
    }
    
    @ZenMethodStatic
    public static IMaterial fire() {
        return ExpandMaterial.FIRE;
    }
    
    @ZenMethodStatic
    public static IMaterial glass() {
        return ExpandMaterial.GLASS;
    }
    
    @ZenMethodStatic
    public static IMaterial gourd() {
        return ExpandMaterial.GOURD;
    }
    
    @ZenMethodStatic
    public static IMaterial grass() {
        return ExpandMaterial.GRASS;
    }
    
    @ZenMethodStatic
    public static IMaterial ground() {
        return ExpandMaterial.GROUND;
    }
    
    @ZenMethodStatic
    public static IMaterial ice() {
        return ExpandMaterial.ICE;
    }
    
    @ZenMethodStatic
    public static IMaterial iron() {
        return ExpandMaterial.IRON;
    }
    
    @ZenMethodStatic
    public static IMaterial lava() {
        return ExpandMaterial.LAVA;
    }
    
    @ZenMethodStatic
    public static IMaterial leaves() {
        return ExpandMaterial.LEAVES;
    }
    
    @ZenMethodStatic
    public static IMaterial packedIce() {
        return ExpandMaterial.PACKED_ICE;
    }
    
    @ZenMethodStatic
    public static IMaterial piston() {
        return ExpandMaterial.PISTON;
    }
    
    @ZenMethodStatic
    public static IMaterial plants() {
        return ExpandMaterial.PLANTS;
    }
    
    @ZenMethodStatic
    public static IMaterial portal() {
        return ExpandMaterial.PORTAL;
    }
    
    @ZenMethodStatic
    public static IMaterial redstoneLight() {
        return ExpandMaterial.REDSTONE_LIGHT;
    }
    
    @ZenMethodStatic
    public static IMaterial rock() {
        return ExpandMaterial.ROCK;
    }
    
    @ZenMethodStatic
    public static IMaterial sand() {
        return ExpandMaterial.SAND;
    }
    
    @ZenMethodStatic
    public static IMaterial snow() {
        return ExpandMaterial.SNOW;
    }
    
    @ZenMethodStatic
    public static IMaterial sponge() {
        return ExpandMaterial.SPONGE;
    }
    
    @ZenMethodStatic
    public static IMaterial structureVoid() {
        return ExpandMaterial.STRUCTURE_VOID;
    }
    
    @ZenMethodStatic
    public static IMaterial tnt() {
        return ExpandMaterial.TNT;
    }
    
    @ZenMethodStatic
    public static IMaterial vine() {
        return ExpandMaterial.VINE;
    }
    
    @ZenMethodStatic
    public static IMaterial water() {
        return ExpandMaterial.WATER;
    }
    
    @ZenMethodStatic
    public static IMaterial web() {
        return ExpandMaterial.WEB;
    }
    
    @ZenMethodStatic
    public static IMaterial wood() {
        return ExpandMaterial.WOOD;
    }
    
    static {
        AIR = new MCMaterial(Material.field_151579_a);
        ANVIL = new MCMaterial(Material.field_151574_g);
        BARRIER = new MCMaterial(Material.field_175972_I);
        CACTUS = new MCMaterial(Material.field_151570_A);
        CAKE = new MCMaterial(Material.field_151568_F);
        CARPET = new MCMaterial(Material.field_151593_r);
        CIRCUITS = new MCMaterial(Material.field_151594_q);
        CLAY = new MCMaterial(Material.field_151571_B);
        CLOTH = new MCMaterial(Material.field_151580_n);
        CORAL = new MCMaterial(Material.field_151589_v);
        CRAFTED_SNOW = new MCMaterial(Material.field_151596_z);
        DRAGON_EGG = new MCMaterial(Material.field_151566_D);
        FIRE = new MCMaterial(Material.field_151581_o);
        GLASS = new MCMaterial(Material.field_151592_s);
        GOURD = new MCMaterial(Material.field_151572_C);
        GRASS = new MCMaterial(Material.field_151577_b);
        GROUND = new MCMaterial(Material.field_151578_c);
        ICE = new MCMaterial(Material.field_151588_w);
        IRON = new MCMaterial(Material.field_151573_f);
        LAVA = new MCMaterial(Material.field_151587_i);
        LEAVES = new MCMaterial(Material.field_151584_j);
        PACKED_ICE = new MCMaterial(Material.field_151598_x);
        PISTON = new MCMaterial(Material.field_76233_E);
        PLANTS = new MCMaterial(Material.field_151585_k);
        PORTAL = new MCMaterial(Material.field_151567_E);
        REDSTONE_LIGHT = new MCMaterial(Material.field_151591_t);
        ROCK = new MCMaterial(Material.field_151576_e);
        SAND = new MCMaterial(Material.field_151595_p);
        SNOW = new MCMaterial(Material.field_151597_y);
        SPONGE = new MCMaterial(Material.field_151583_m);
        STRUCTURE_VOID = new MCMaterial(Material.field_189963_J);
        TNT = new MCMaterial(Material.field_151590_u);
        VINE = new MCMaterial(Material.field_151582_l);
        WATER = new MCMaterial(Material.field_151586_h);
        WEB = new MCMaterial(Material.field_151569_G);
        WOOD = new MCMaterial(Material.field_151575_d);
    }
}
