// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.events;

import com.feed_the_beast.ftbquests.quest.QuestFile;

public class ClearFileCacheEvent extends FTBQuestsEvent
{
    private final QuestFile file;
    
    public ClearFileCacheEvent(final QuestFile f) {
        this.file = f;
    }
    
    public QuestFile getFile() {
        return this.file;
    }
}
