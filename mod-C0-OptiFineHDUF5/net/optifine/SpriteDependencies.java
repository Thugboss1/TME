// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

import java.util.Iterator;
import net.optifine.reflect.ReflectorForge;
import java.util.List;

public class SpriteDependencies
{
    private static int countDependenciesTotal;
    
    public static cdq resolveDependencies(final List<cdq> listRegisteredSprites, final int ix, final cdp textureMap) {
        cdq sprite;
        for (sprite = listRegisteredSprites.get(ix); resolveOne(listRegisteredSprites, ix, sprite, textureMap); sprite = listRegisteredSprites.get(ix)) {}
        sprite.isDependencyParent = false;
        return sprite;
    }
    
    private static boolean resolveOne(final List<cdq> listRegisteredSprites, final int ix, final cdq sprite, final cdp textureMap) {
        int countDep = 0;
        for (final nf locDep : sprite.getDependencies()) {
            Config.detail("Sprite dependency: " + sprite.i() + " <- " + locDep);
            ++SpriteDependencies.countDependenciesTotal;
            cdq spriteDep = textureMap.getRegisteredSprite(locDep);
            if (spriteDep == null) {
                spriteDep = textureMap.a(locDep);
            }
            else {
                final int ixDep = listRegisteredSprites.indexOf(spriteDep);
                if (ixDep <= ix + countDep) {
                    continue;
                }
                if (spriteDep.isDependencyParent) {
                    final String error = "circular dependency: " + sprite.i() + " -> " + spriteDep.i();
                    final nf locSpritePng = textureMap.a(sprite);
                    ReflectorForge.FMLClientHandler_trackBrokenTexture(locSpritePng, error);
                    break;
                }
                listRegisteredSprites.remove(ixDep);
            }
            sprite.isDependencyParent = true;
            listRegisteredSprites.add(ix + countDep, spriteDep);
            ++countDep;
        }
        return countDep > 0;
    }
    
    public static void reset() {
        SpriteDependencies.countDependenciesTotal = 0;
    }
    
    public static int getCountDependencies() {
        return SpriteDependencies.countDependenciesTotal;
    }
}
