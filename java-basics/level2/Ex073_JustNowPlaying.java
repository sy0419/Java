
 // 방금그곡
 // 라디오에서 재생된 음악의 정보를 바탕으로 네오가 기억한 멜로디와 일치하는 곡을 찾는다.
 // 방금그곡 서비스에서는 음악 제목, 재생 시작 시각, 종료 시각, 악보 정보를 제공한다.
 // 네오가 기억한 멜로디는 음악이 반복 재생되는 과정에서 처음과 끝이 이어진 부분일 수도 있다.
 // 음악은 반드시 처음부터 재생되며, 재생 시간이 악보의 길이보다 길면 처음부터 반복해서 재생한다.
 // 재생 시간이 악보의 길이보다 짧으면 처음부터 재생 시간만큼만 재생한다.
 // 각 음은 1분에 하나씩 재생된다.
 // 기억한 멜로디가 실제 재생된 음악에 포함되어 있는지 확인한다.
 // 조건에 일치하는 음악이 여러 개라면 재생 시간이 가장 긴 음악을 선택한다.
 // 재생 시간이 같다면 먼저 입력된 음악을 선택한다.
 // 일치하는 음악이 없다면 "(None)"을 반환한다.

 // 입력 형식
 // m은 네오가 기억한 멜로디를 나타내는 문자열이다.
 // musicinfos는 방송된 곡의 정보를 담고 있는 문자열 배열이다.
 // 각 곡의 정보는 시작 시각, 종료 시각, 음악 제목, 악보 순서로 쉼표(,)로 구분된다.

 // 출력 형식
 // 조건과 일치하는 음악 제목을 반환한다.

 // 제한사항
 // m은 음 1개 이상 1439개 이하로 구성된다.
 // musicinfos는 100개 이하의 곡 정보를 담고 있다.
 // 음악의 시작 시각과 종료 시각은 24시간 HH:MM 형식이다.
 // 음악 제목은 쉼표(,) 이외의 출력 가능한 문자로 표현되며 길이는 1 이상 64 이하이다.
 // 악보 정보는 음 1개 이상 1439개 이하로 구성된다.
 // 사용되는 음은 C, C#, D, D#, E, F, F#, G, G#, A, A#, B의 12개이다.
 // 음악이 00:00를 넘겨서까지 재생되는 일은 없다.

 // 입출력 예
 //          m                         musicinfos                                      answer
 //     "ABCDEFG"          ["12:00,12:14,HELLO,CDEFGAB",                          "HELLO"
 //                        "13:00,13:05,WORLD,ABCDEF"]
 // "CC#BCC#BCC#BCC#B"     ["03:00,03:30,FOO,CC#B",                               "FOO"
 //                        "04:00,04:08,BAR,CC#BCC#BCC#B"]
 //        "ABC"            ["12:00,12:14,HELLO,C#DEFGAB",                       "WORLD"
 //                        "13:00,13:05,WORLD,ABCDEF"]

 // 입출력 예 설명
 // 예제 #1
 // HELLO는 악보 길이가 7분이지만 14분 동안 재생되므로
 // CDEFGABCDEFGAB로 반복 재생된다.
 // 따라서 기억한 멜로디 ABCDEFG가 포함되어 있어 HELLO를 반환한다.
 //
 // 예제 #3
 // HELLO는 C#DEFGABC#DEFGAB로 재생된다.
 // 이 안의 ABC#은 기억한 멜로디 ABC와 일치하지 않는다.
 // WORLD는 ABCDE로 재생되므로 WORLD를 반환한다.

 // Just Now Playing
 // Find the song that matches Neo's remembered melody using the information
 // about songs played on the radio.
 // The service provides each song's title, start time, end time, and sheet music.
 // The remembered melody may cross the boundary between the end and beginning
 // of a song when the song is played repeatedly.
 // A song always starts from the beginning.
 // If the playback time is longer than the sheet music, the music repeats from the beginning.
 // If the playback time is shorter, only the corresponding part is played.
 // Each note is played for one minute.
 // Check whether the remembered melody appears in the music that was actually played.
 // If multiple songs match, select the song with the longest playback time.
 // If playback times are equal, select the song that appeared first in the input.
 // If no song matches, return "(None)".

 // Input Format
 // m is a string containing Neo's remembered melody.
 // musicinfos is an array of strings containing information about songs played on the radio.
 // Each song's information consists of the start time, end time, title, and sheet music,
 // separated by commas.

 // Output Format
 // Return the title of the song that matches the conditions.

 // Constraints
 // m consists of 1 to 1439 notes.
 // musicinfos contains at most 100 song records.
 // Start and end times use the 24-hour HH:MM format.
 // Song titles contain printable characters except commas and have a length of 1 to 64.
 // Sheet music consists of 1 to 1439 notes.
 // The 12 possible notes are C, C#, D, D#, E, F, F#, G, G#, A, A#, and B.
 // A song never plays past 00:00.

 // Examples
 //          m                         musicinfos                                      answer
 //     "ABCDEFG"          ["12:00,12:14,HELLO,CDEFGAB",                          "HELLO"
 //                        "13:00,13:05,WORLD,ABCDEF"]
 // "CC#BCC#BCC#BCC#B"     ["03:00,03:30,FOO,CC#B",                               "FOO"
 //                        "04:00,04:08,BAR,CC#BCC#BCC#B"]
 //        "ABC"            ["12:00,12:14,HELLO,C#DEFGAB",                       "WORLD"
 //                        "13:00,13:05,WORLD,ABCDEF"]

 // Example Explanation
 // Example #1
 // HELLO has 7 notes in its sheet music but plays for 14 minutes.
 // Therefore, it is played repeatedly as CDEFGABCDEFGAB.
 // Since the remembered melody ABCDEFG is included, return HELLO.
 //
 // Example #3
 // HELLO is played as C#DEFGABC#DEFGAB.
 // The sequence ABC# inside it does not match the remembered melody ABC.
 // WORLD is played as ABCDE, so return WORLD.

public class Ex073_JustNowPlaying {
    public static void main(String[] args) {
        System.out.println(solution("ABCDEFG", new String[] {"12:00,12:14,HELLO,CDEFGAB", "13:00,13:05,WORLD,ABCDEF"}));
        System.out.println(solution("CC#BCC#BCC#BCC#B", new String[] {"03:00,03:30,FOO,CC#B", "04:00,04:08,BAR,CC#BCC#BCC#B"}));
        System.out.println(solution("ABC", new String[] {"12:00,12:14,HELLO,C#DEFGAB", "13:00,13:05,WORLD,ABCDEF"}));
    }

    public static String solution(String m, String[] musicinfos) {
        String musicName = "(None)";
        int maxPlayedTime = -1;

        // # 기억한 멜로디의 반음 올림 음표를 소문자로 변환한다 # Convert sharp notes in the remembered melody to lowercase letters
        m = m.replace("C#", "c")
             .replace("D#", "d")
             .replace("F#", "f")
             .replace("G#", "g")
             .replace("A#", "a");

        for (String musicinfo1 : musicinfos) {
            String[] musicinfo = musicinfo1.split(",");
            String startTime = musicinfo[0];
            String endTime = musicinfo[1];
            String title = musicinfo[2];
            String melody = musicinfo[3];

            // # 악보의 반음 올림 음표를 소문자로 변환한다 # Convert sharp notes in the sheet music to lowercase letters
            melody = melody.replace("C#", "c")
                    .replace("D#", "d")
                    .replace("F#", "f")
                    .replace("G#", "g")
                    .replace("A#", "a");

            int melodyLength = melody.length();

            // # 재생 시작 시각과 종료 시각을 분 단위로 변환한다 # Convert the start and end times into minutes
            String[] start = startTime.split(":");
            int startHour = Integer.parseInt(start[0]);
            int startMinute = Integer.parseInt(start[1]);
            int startTotalMinutes = startHour * 60 + startMinute;

            String[] end = endTime.split(":");
            int endHour = Integer.parseInt(end[0]);
            int endMinute = Integer.parseInt(end[1]);
            int endTotalMinutes = endHour * 60 + endMinute;

            // # 실제 재생 시간을 계산한다 # Calculate the actual playback duration
            int playedTime = endTotalMinutes - startTotalMinutes;

            String playedMelody = "";

            // # 재생 시간이 악보 길이보다 짧거나 같으면 필요한 부분만 사용한다 # Use only the required part if playback is no longer than the sheet music
            if (playedTime <= melodyLength) {
                playedMelody = melody.substring(0, playedTime);
            } else {
                // # 재생 시간에 맞춰 악보가 반복될 횟수를 계산한다 # Calculate how many times the sheet music must repeat
                int repeatCount = playedTime / melodyLength;

                if (playedTime % melodyLength != 0) {
                    repeatCount++;
                }

                // # 악보를 반복한 뒤 실제 재생 시간만큼 잘라낸다 # Repeat the sheet music and trim it to the actual playback duration
                playedMelody = melody.repeat(repeatCount);
                playedMelody = playedMelody.substring(0, playedTime);
            }

            // # 기억한 멜로디가 실제 재생된 멜로디에 포함되는지 확인한다 # Check whether the remembered melody appears in the played melody
            if (playedMelody.contains(m)) {
                // # 일치하는 곡 중 재생 시간이 가장 긴 곡을 선택한다 # Select the matching song with the longest playback duration
                if (playedTime > maxPlayedTime) {
                    musicName = title;
                    maxPlayedTime = playedTime;
                }
            }
        }

        return musicName;
    }
}