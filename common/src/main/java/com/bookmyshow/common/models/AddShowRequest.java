package com.bookmyshow.common.models;

import java.time.LocalDateTime;

public record AddShowRequest( String movieName,
                              LocalDateTime startTime,
                              String screenName) {
}
