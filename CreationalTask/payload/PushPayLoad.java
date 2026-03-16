package CreationalTask.payload;

public class PushPayLoad {

    private final String title;
    private final String body;
    private final String imageUrl;
    private final String priority;

    private PushPayLoad(Builder builder) {
        this.title = builder.title;
        this.body = builder.body;
        this.imageUrl = builder.imageUrl;
        this.priority = builder.priority;
    }

    public String getTitle() {
        return title;
    }

    public String getBody() {
        return body;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public String getPriority() {
        return priority;
    }

    public String getNotification() {
        return "PushPayLoad{" +
                "title='" + title + '\'' +
                ", body='" + body + '\'' +
                ", imageUrl='" + imageUrl + '\'' +
                ", priority='" + priority + '\'' +
                '}';
    }

    public static class Builder {
        private String title;
        private String body;
        private String imageUrl;
        private String priority;

        public Builder setTitle(String title) {
            this.title = title;
            return this;
        }

        public Builder setBody(String body) {
            this.body = body;
            return this;
        }

        public Builder setImageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
            return this;
        }

        public Builder setPriority(String priority) {
            this.priority = priority;
            return this;
        }

        public PushPayLoad build() {
            return new PushPayLoad(this);
        }
    }

}
