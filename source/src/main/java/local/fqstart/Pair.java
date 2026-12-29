package local.fqstart;

final class Pair {
    static boolean target(int id, Object name) {
        switch (id) {
            case 2: return "chapter_comment".equals(name);
            case 3: return "idea_comment".equals(name);
            case 4: return "in_book".equals(name);
            case 5: return "book_comment".equals(name);
            case 25: return "all_ugc".equals(name);
            default: return false;
        }
    }
}
