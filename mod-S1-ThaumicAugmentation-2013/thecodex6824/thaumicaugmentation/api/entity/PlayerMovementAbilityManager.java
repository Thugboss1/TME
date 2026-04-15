// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.entity;

import net.minecraft.entity.player.PlayerCapabilities;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.function.Predicate;
import java.util.function.BiFunction;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import java.util.LinkedList;
import net.minecraft.entity.player.EntityPlayer;
import java.util.WeakHashMap;

public final class PlayerMovementAbilityManager
{
    private static WeakHashMap<EntityPlayer, FlyData> flyData;
    private static WeakHashMap<EntityPlayer, OldMovementData> oldMovementValues;
    private static WeakHashMap<EntityPlayer, LinkedList<PlayerFunctions>> players;
    
    private PlayerMovementAbilityManager() {
    }
    
    public static boolean isValidSideForMovement(final EntityPlayer player) {
        return player.func_130014_f_().field_72995_K || (FMLCommonHandler.instance().getSide() == Side.SERVER && TAConfig.serverMovementCalculation.getValue());
    }
    
    public static void put(final EntityPlayer player, final BiFunction<EntityPlayer, MovementType, Float> func, final Predicate<EntityPlayer> continueApplying) {
        if (!PlayerMovementAbilityManager.oldMovementValues.containsKey(player)) {
            PlayerMovementAbilityManager.oldMovementValues.put(player, new OldMovementData(0.0f, 0.0f));
        }
        if (PlayerMovementAbilityManager.players.containsKey(player)) {
            PlayerMovementAbilityManager.players.get(player).add(new PlayerFunctions(func, continueApplying));
        }
        else {
            final LinkedList<PlayerFunctions> newList = new LinkedList<PlayerFunctions>();
            newList.add(new PlayerFunctions(func, continueApplying));
            PlayerMovementAbilityManager.players.put(player, newList);
        }
    }
    
    public static boolean remove(final EntityPlayer player, final BiFunction<EntityPlayer, MovementType, Float> func, final Predicate<EntityPlayer> pred) {
        final boolean result = PlayerMovementAbilityManager.players.remove(player.func_189512_bd(), new PlayerFunctions(func, pred));
        if (PlayerMovementAbilityManager.players.containsKey(player) && PlayerMovementAbilityManager.players.get(player).size() == 0) {
            final OldMovementData data = PlayerMovementAbilityManager.oldMovementValues.get(player);
            player.field_70138_W -= data.stepHeight;
            player.field_71102_ce -= data.speedInAir;
            PlayerMovementAbilityManager.players.remove(player);
            if (PlayerMovementAbilityManager.oldMovementValues.containsKey(player)) {
                PlayerMovementAbilityManager.oldMovementValues.remove(player);
            }
        }
        return result;
    }
    
    public static boolean playerHasAbility(final EntityPlayer player, final BiFunction<EntityPlayer, MovementType, Float> func, final Predicate<EntityPlayer> pred) {
        return PlayerMovementAbilityManager.players.containsKey(player) && PlayerMovementAbilityManager.players.get(player).contains(new PlayerFunctions(func, pred));
    }
    
    private static boolean isPlayerMovingNotVertically(final EntityPlayer player) {
        return player.field_191988_bg > 1.0E-4f || player.field_191988_bg < -1.0E-4f || player.field_70702_br > 0.0f || player.field_70702_br < -1.0E-4f;
    }
    
    private static void movePlayer(final EntityPlayer player, final float factor) {
        if ((player.field_191988_bg > 1.0E-4f || player.field_191988_bg < -1.0E-4f) && (player.field_70702_br > 0.0f || player.field_70702_br < -1.0E-4f)) {
            final float normalized = (float)Math.sqrt(player.field_70702_br * player.field_70702_br + player.field_191988_bg * player.field_191988_bg);
            player.func_191958_b(factor * (Math.signum(player.field_70702_br) / ((normalized > 1.0f) ? normalized : (1.0f / normalized))), 0.0f, factor * (Math.signum(player.field_191988_bg) / ((normalized > 1.0f) ? normalized : (1.0f / normalized))), 1.0f);
        }
        else if (player.field_191988_bg > 1.0E-4f || player.field_191988_bg < -1.0E-4f) {
            player.func_191958_b(0.0f, 0.0f, factor * Math.signum(player.field_191988_bg), 1.0f);
        }
        else {
            player.func_191958_b(factor * Math.signum(player.field_70702_br), 0.0f, 0.0f, 1.0f);
        }
    }
    
    public static void tick(final EntityPlayer player) {
        if (PlayerMovementAbilityManager.players.containsKey(player)) {
            final OldMovementData data = PlayerMovementAbilityManager.oldMovementValues.get(player);
            player.field_70138_W -= data.stepHeight;
            player.field_71102_ce -= data.speedInAir;
            data.stepHeight = 0.0f;
            data.speedInAir = 0.0f;
            final ListIterator<PlayerFunctions> it = PlayerMovementAbilityManager.players.get(player).listIterator();
            while (it.hasNext()) {
                final PlayerFunctions func = it.next();
                if (!func.continueFunction.test(player)) {
                    it.remove();
                    if (!PlayerMovementAbilityManager.players.containsKey(player) || PlayerMovementAbilityManager.players.get(player).size() != 0 || !PlayerMovementAbilityManager.oldMovementValues.containsKey(player)) {
                        continue;
                    }
                    PlayerMovementAbilityManager.players.remove(player);
                    PlayerMovementAbilityManager.oldMovementValues.remove(player);
                }
                else {
                    final OldMovementData oldMovementData = data;
                    oldMovementData.stepHeight += func.tickFunction.apply(player, MovementType.STEP_HEIGHT);
                    final OldMovementData oldMovementData2 = data;
                    oldMovementData2.speedInAir += func.tickFunction.apply(player, MovementType.JUMP_FACTOR);
                    if (player.field_70122_E && isPlayerMovingNotVertically(player)) {
                        movePlayer(player, func.tickFunction.apply(player, player.func_70090_H() ? MovementType.WATER_GROUND : MovementType.DRY_GROUND));
                    }
                    else {
                        if (player.field_191988_bg <= 0.0f || !player.func_70090_H()) {
                            continue;
                        }
                        movePlayer(player, func.tickFunction.apply(player, MovementType.WATER_SWIM));
                    }
                }
            }
            player.field_70138_W += data.stepHeight;
            player.field_71102_ce += data.speedInAir;
        }
    }
    
    public static void onJump(final EntityPlayer player) {
        if (PlayerMovementAbilityManager.players.containsKey(player)) {
            for (final PlayerFunctions func : PlayerMovementAbilityManager.players.get(player)) {
                player.field_70181_x += func.tickFunction.apply(player, MovementType.JUMP_BEGIN);
            }
        }
    }
    
    public static void recordFlyState(final EntityPlayer player) {
        PlayerMovementAbilityManager.flyData.put(player, new FlyData(player.field_71075_bZ.field_75101_c, player.field_71075_bZ.field_75100_b, player.field_71075_bZ.func_75093_a()));
    }
    
    public static boolean popAndApplyFlyState(final EntityPlayer player) {
        final FlyData data = PlayerMovementAbilityManager.flyData.remove(player);
        if (data != null) {
            if (!player.func_184812_l_() && !player.func_175149_v()) {
                player.field_71075_bZ.field_75101_c = data.flyEnabled;
                final PlayerCapabilities field_71075_bZ = player.field_71075_bZ;
                field_71075_bZ.field_75100_b &= data.wasFlying;
            }
            player.field_71075_bZ.field_75096_f = data.flySpeed;
            player.func_71016_p();
            return true;
        }
        return false;
    }
    
    static {
        PlayerMovementAbilityManager.flyData = new WeakHashMap<EntityPlayer, FlyData>();
        PlayerMovementAbilityManager.oldMovementValues = new WeakHashMap<EntityPlayer, OldMovementData>();
        PlayerMovementAbilityManager.players = new WeakHashMap<EntityPlayer, LinkedList<PlayerFunctions>>();
    }
    
    public enum MovementType
    {
        DRY_GROUND, 
        WATER_GROUND, 
        WATER_SWIM, 
        JUMP_BEGIN, 
        JUMP_FACTOR, 
        STEP_HEIGHT;
    }
    
    private static final class PlayerFunctions
    {
        public BiFunction<EntityPlayer, MovementType, Float> tickFunction;
        public Predicate<EntityPlayer> continueFunction;
        
        public PlayerFunctions(final BiFunction<EntityPlayer, MovementType, Float> func, final Predicate<EntityPlayer> pred) {
            this.tickFunction = func;
            this.continueFunction = pred;
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj instanceof PlayerFunctions) {
                final PlayerFunctions func = (PlayerFunctions)obj;
                return this.tickFunction.equals(func.tickFunction) && this.continueFunction.equals(func.continueFunction);
            }
            return false;
        }
        
        @Override
        public int hashCode() {
            int ret = 217;
            ret += this.tickFunction.hashCode();
            ret *= 31;
            ret += this.continueFunction.hashCode();
            return ret;
        }
    }
    
    private static final class OldMovementData
    {
        public float stepHeight;
        public float speedInAir;
        
        public OldMovementData(final float s, final float j) {
            this.stepHeight = s;
            this.speedInAir = j;
        }
    }
    
    private static final class FlyData
    {
        public boolean flyEnabled;
        public boolean wasFlying;
        public float flySpeed;
        
        public FlyData(final boolean e, final boolean f, final float s) {
            this.flyEnabled = e;
            this.wasFlying = f;
            this.flySpeed = s;
        }
    }
}
