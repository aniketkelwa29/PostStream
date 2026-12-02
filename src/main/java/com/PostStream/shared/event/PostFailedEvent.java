package com.PostStream.shared.event;

public record PostFailedEvent(    String postId,
                                  String reason) {
}
