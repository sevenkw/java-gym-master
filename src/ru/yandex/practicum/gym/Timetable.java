package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private Map<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable = new HashMap<>();


    public void addNewTrainingSession(TrainingSession trainingSession) {
        DayOfWeek day = trainingSession.getDayOfWeek();
        TreeMap<TimeOfDay, List<TrainingSession>> sessionsByTime = timetable.get(day);

        if (sessionsByTime == null) {
            sessionsByTime = new TreeMap<>();
            timetable.put(day, sessionsByTime);
        }

        TimeOfDay timeOfDay = trainingSession.getTimeOfDay();
        List<TrainingSession> sessionsAtTime = sessionsByTime.get(timeOfDay);

        if (sessionsAtTime == null) {
            sessionsAtTime = new ArrayList<>();
            sessionsByTime.put(timeOfDay, sessionsAtTime);
        }

        sessionsAtTime.add(trainingSession);

    }

    public List<TrainingSession> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        TreeMap<TimeOfDay, List<TrainingSession>> sessionByTime = timetable.get(dayOfWeek);
        if (sessionByTime == null) {
            return Collections.emptyList();
        }

        List<TrainingSession> res = new ArrayList<>();

        for (List<TrainingSession> trainingSessions : sessionByTime.values()) {
            res.addAll(trainingSessions);
        }
        return res;
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        TreeMap<TimeOfDay, List<TrainingSession>> sessionByTime = timetable.get(dayOfWeek);
        if (sessionByTime == null) {
            return Collections.emptyList();
        }

        List<TrainingSession> sessions = sessionByTime.get(timeOfDay);
        if (sessions == null) {
            return Collections.emptyList();
        }
        return sessions;
    }

    public List<CounterOfTrainings> getCountByCoaches() {
        Map<Coach, Integer> countOfTraining = new HashMap<>();

        for (DayOfWeek day : timetable.keySet()) {
            TreeMap<TimeOfDay, List<TrainingSession>> sessionByTime = timetable.get(day);
            for (TimeOfDay timeOfDay : sessionByTime.keySet()) {
                List<TrainingSession> trainingSessions = sessionByTime.get(timeOfDay);
                for (TrainingSession ts : trainingSessions) {
                    Coach coach = ts.getCoach();
                    if (countOfTraining.containsKey(coach)) {
                        int count = countOfTraining.get(coach);
                        count++;
                        countOfTraining.put(coach, count);
                    } else {
                        countOfTraining.put(coach, 1);
                    }
                }
            }
        }

        List<CounterOfTrainings> counters = new ArrayList<>();
        for (Map.Entry<Coach, Integer> entry: countOfTraining.entrySet()) {
            Coach coach = entry.getKey();
            Integer count = entry.getValue();
            counters.add(new CounterOfTrainings(coach, count));
        }

        Collections.sort(counters);

        return counters;
    }


}
