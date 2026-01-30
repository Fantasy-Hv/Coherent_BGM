package com.yian.cherentbgm;

import com.mojang.logging.LogUtils;
import net.minecraft.sounds.Music;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.SelectMusicEvent;
import org.slf4j.Logger;

@EventBusSubscriber
public class MusicSelectEventHandler {
    private static final int ONE_SECOND = 20;// 20 ticks per second
    private static final int default_minDelay = 1200; // 1min
    private static final int default_maxDelay = 6000; // 5min
    static Logger LOGGER = LogUtils.getLogger();
    @SubscribeEvent
    public static void handleEvent(SelectMusicEvent event) {
        Music music = event.getMusic();
        if (music == null) return;

        boolean should_replace = music.replaceCurrentMusic()|| event.getPlayingMusic() == null;
        Music new_music = new Music(music.getEvent(), Config.MUSIC_MIN_INTERVAL.get()*ONE_SECOND,Config.MUSIC_MAX_INTERVAL.get()*ONE_SECOND, should_replace );
        LOGGER.debug("MusicEventInterceptor: music playing :{}", event.getPlayingMusic()!=null);
        LOGGER.debug("MusicEventInterceptor: interval :{{}s,{}s} ",default_minDelay,default_maxDelay );
        event.setMusic(new_music);
    }
}
